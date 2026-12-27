import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.IntervalSet;
import org.antlr.v4.runtime.tree.*;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;


public class ParserMain {

    public static void main(String[] args) throws Exception {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        if (args.length < 1) { out.println("Usage: java ParserMain <file.js> [--lisp]"); System.exit(2); }
        boolean lisp = args.length > 1 && args[1].equals("--lisp");

        CharStream input = CharStreams.fromPath(Path.of(args[0]), StandardCharsets.UTF_8);
        JSLexer lexer = new JSLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        JSParser parser = new JSParser(tokens);

        FriendlyErrors errors = new FriendlyErrors();
        lexer.removeErrorListeners();
        lexer.addErrorListener(errors);
        parser.removeErrorListeners();
        parser.addErrorListener(errors);

        tokens.fill();
        List<String> lexicalErrors = malformedTokenMessages(tokens.getTokens(), lexer.getVocabulary());
        if (!lexicalErrors.isEmpty()) {
            for (String message : lexicalErrors) out.println(message);
            out.println("--- Syntax Errors: " + lexicalErrors.size() + " ---");
            System.exit(1);
        }

        tokens.seek(0);
        ParseTree tree = parser.program();

        if (errors.messages.isEmpty()) errors.messages.addAll(ExtraChecks.run(tree));

        if (errors.messages.isEmpty()) {
            if (lisp) out.println(lisp(tree, parser));
            else print(tree, parser, 0, out);
            out.println("--- Syntax Errors: 0 ---");
        } else {
            for (String m : errors.messages) out.println(m);
            out.println("--- Syntax Errors: " + errors.messages.size() + " ---");
            System.exit(1);
        }
    }

    private static List<String> malformedTokenMessages(List<Token> all, Vocabulary vocabulary) {
        List<String> result = new ArrayList<>();
        Set<String> reported = new HashSet<>();
        for (Token token : all) {
            String name = vocabulary.getSymbolicName(token.getType());
            if (name == null) continue;
            boolean malformed = name.equals("ERROR_CHAR") || name.equals("INVALID_NUMBER")
                    || name.startsWith("UNTERMINATED") || name.startsWith("INVALID")
                    || name.startsWith("BAD");
            if (!malformed) continue;
            String key = token.getLine() + ":" + token.getCharPositionInLine() + ":" + name;
            if (!reported.add(key)) continue;
            String value = token.getText() == null ? "" : token.getText().replace("\n", "\\n");
            if (value.length() > 24) value = value.substring(0, 24) + "...";
            String explanation = switch (name) {
                case "ERROR_CHAR" -> "unrecognized character";
                case "INVALID_NUMBER" -> "invalid numeric literal";
                case "UNTERMINATED_STRING" -> "string literal is not closed before the line ends or file ends";
                case "UNTERMINATED_COMMENT" -> "block comment is not closed";
                case "UNTERMINATED_TEMPLATE" -> "template literal is not closed";
                case "UNTERMINATED_TEMPLATE_SUBSTITUTION" -> "template substitution is not closed";
                case "UNTERMINATED_REGEX" -> "regular-expression literal is not closed";
                default -> "malformed token";
            };
            result.add("Lexical error at " + token.getLine() + ":" + (token.getCharPositionInLine() + 1)
                    + " - " + explanation + (value.isEmpty() ? "" : ": '" + value + "'") + ".");
        }
        return result;
    }

    private static String lisp(ParseTree node, Parser parser) {
        if (node instanceof TerminalNode) return "[" + node.getText().replace("\n", "\\n").replace(" ", "_") + "]";
        StringBuilder sb = new StringBuilder("(").append(Trees.getNodeText(node, parser));
        for (int i = 0; i < node.getChildCount(); i++) sb.append(' ').append(lisp(node.getChild(i), parser));
        return sb.append(')').toString();
    }

    private static void print(ParseTree node, Parser parser, int depth, PrintStream out) {
        out.println("  ".repeat(depth) + Trees.getNodeText(node, parser));
        for (int i = 0; i < node.getChildCount(); i++) print(node.getChild(i), parser, depth + 1, out);
    }

    static class FriendlyErrors extends BaseErrorListener {
        final List<String> messages = new ArrayList<>();
        private int lastLine = -1, lastCol = -1;

        @Override
        public void syntaxError(Recognizer<?, ?> rec, Object sym, int line, int col,
                                String msg, RecognitionException e) {
            if (line == lastLine && col == lastCol) return;      // one error per position
            lastLine = line; lastCol = col;
            String where = "Syntax error at " + line + ":" + (col + 1) + " - ";

            if (!(rec instanceof Parser p)) {                      // error from the lexer
                messages.add(where + "invalid or unexpected character/token: " + msg);
                return;
            }
            Vocabulary v = p.getVocabulary();
            Token t = (Token) sym;
            String found = describe(t, v);

            String sn = t.getType() > 0 ? v.getSymbolicName(t.getType()) : "EOF";
            if (sn != null && (sn.startsWith("UNTERMINATED") || sn.equals("ERROR_CHAR")
                    || sn.startsWith("INVALID") || sn.startsWith("BAD"))) {
                messages.add(where + "malformed token " + found + " (" + sn.toLowerCase().replace('_', ' ') + ")");
                return;
            }

            if (sn != null && (sn.equals("ASSIGN") || sn.endsWith("_ASSIGN")) && e instanceof NoViableAltException) {
                messages.add(where + "invalid assignment target: the left side of " + found
                        + " must be a variable or a property (a, a.b, a[i]), not a literal or an expression");
                return;
            }
            if (t.getType() == Token.EOF) {
                messages.add(where + "unexpected end of file - something is not closed or not finished "
                        + "(a missing '}', ')', ']' or an incomplete statement)");
                return;
            }

            IntervalSet exp = p.getExpectedTokens();
            String expected = expectedText(exp, v);

            if (e instanceof NoViableAltException) {
                messages.add(where + "unexpected " + found + " - the statement/expression here is not valid"
                        + (expected.isEmpty() ? "" : " (expected " + expected + ")"));
            } else if (e instanceof org.antlr.v4.runtime.InputMismatchException || e instanceof FailedPredicateException) {
                String extra = e instanceof FailedPredicateException
                        ? " (a ';' or a new line is required between statements)" : "";
                messages.add(where + "unexpected " + found + (expected.isEmpty() ? "" : ", expected " + expected) + extra);
            } else if (msg.startsWith("missing ")) {
                messages.add(where + msg);
            } else if (msg.startsWith("extraneous input")) {
                messages.add(where + "unexpected " + found + (expected.isEmpty() ? "" : ", expected " + expected));
            } else {
                messages.add(where + msg);
            }
        }

        private static String pretty(String sn) {
            if (sn == null) return null;
            switch (sn) {
                case "ASSIGN": return "'='";      case "COMMA": return "','";
                case "SEMI": return "';'";        case "COLON": return "':'";
                case "LPAREN": return "'('";      case "RPAREN": return "')'";
                case "LBRACE": return "'{'";      case "RBRACE": return "'}'";
                case "LBRACK": return "'['";      case "RBRACK": return "']'";
                case "DOT": return "'.'";         case "ARROW": return "'=>'";
                case "QUESTION": return "'?'";    case "ELLIPSIS": return "'...'";
            }
            if (sn.matches("[A-Z]+") && !sn.equals("IDENTIFIER")) return "'" + sn.toLowerCase() + "'";
            return null;
        }

        private static String describe(Token t, Vocabulary v) {
            if (t.getType() == Token.EOF) return "end of file";
            String text = t.getText();
            if (text.length() > 20) text = text.substring(0, 20) + "...";
            return "'" + text.replace("\n", "\\n") + "'";
        }

        private static String expectedText(IntervalSet s, Vocabulary v) {
            List<String> names = new ArrayList<>();
            for (int ty : s.toList()) {
                if (ty == Token.EOF) { names.add("end of file"); continue; }
                String lit = JSLexer.VOCABULARY.getLiteralName(ty);
                if (lit == null) lit = pretty(v.getSymbolicName(ty));
                if (lit != null) names.add(lit);
                else {
                    String sn = v.getSymbolicName(ty);
                    if (sn == null) continue;
                    if (sn.equals("IDENTIFIER")) names.add("an identifier");
                    else if (sn.startsWith("TEMPLATE")) continue;
                    else if (sn.equals("STRING") || sn.equals("INTEGER") || sn.equals("FLOAT")
                            || sn.equals("REGEX") || sn.equals("BOOLEAN")) continue;
                    else names.add(sn);
                }
            }
            if (names.size() > 8) return "an expression or a statement";
            if (names.isEmpty()) return "";
            return String.join(" or ", names);
        }
    }
}
