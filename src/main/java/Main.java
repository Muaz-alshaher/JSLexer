import org.antlr.v4.runtime.*;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: java Main <file.js>");
            return;
        }

        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);

        CharStream input = CharStreams.fromPath(Path.of(args[0]), StandardCharsets.UTF_8);
        JSLexer lexer = new JSLexer(input);
        Vocabulary vocab = lexer.getVocabulary();
        List<String> errors = new ArrayList<>();

        lexer.removeErrorListeners();
        lexer.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> r, Object sym, int line, int col,
                                    String msg, RecognitionException e) {
                errors.add("Error at " + line + ":" + col + " Invalid or unexpected token: " + msg);
            }
        });

        out.println("--- Tokens Found ---");
        Token t;
        while ((t = lexer.nextToken()).getType() != Token.EOF) {
            String type = vocab.getSymbolicName(t.getType());
            int line = t.getLine();
            int col = t.getCharPositionInLine();
            String text = t.getText();

            String problem = describeError(type);
            if (problem != null) {
                errors.add("Error at " + line + ":" + col + " Invalid or unexpected token: "
                        + problem + " '" + shorten(text) + "'");
                continue;
            }

            out.println("Text: [" + shorten(text) + "] -> Type: " + type + " (" + line + ":" + col + ")");

            if (type.equals("STRING") || type.startsWith("TEMPLATE_")) {
                checkEscapes(text, line, col, errors);
            }
        }

        if (lexer.hasOpenTemplate()) {
            errors.add("Error at " + lexer.getLine() + ":" + lexer.getCharPositionInLine()
                    + " Invalid or unexpected token: unterminated template literal or substitution (missing closing delimiter)");
        }

        out.println("--- Lexical Errors: " + errors.size() + " ---");
        errors.forEach(out::println);
    }

    private static String describeError(String type) {
        switch (type) {
            case "ERROR_CHAR":                  return "unexpected character";
            case "UNTERMINATED_STRING":         return "unterminated string";
            case "UNTERMINATED_COMMENT":        return "unterminated comment";
            case "UNTERMINATED_TEMPLATE":       return "unterminated template literal";
            case "UNTERMINATED_TEMPLATE_PART":  return "unterminated template literal";
            case "UNTERMINATED_TEMPLATE_SUBSTITUTION": return "unterminated template substitution";
            case "UNTERMINATED_REGEX":          return "unterminated regular expression";
            case "INVALID_NUMBER":              return "malformed number";
            default:                            return null;
        }
    }

    private static void checkEscapes(String s, int line, int col, List<String> errors) {
        int curLine = line, curCol = col;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '\\' && i + 1 < s.length()) {
                char n = s.charAt(i + 1);
                boolean ok = true;
                if (n == 'x') {
                    ok = isHex(s, i + 2, 2);
                } else if (n == 'u') {
                    if (i + 2 < s.length() && s.charAt(i + 2) == '{') {
                        int j = i + 3;
                        while (j < s.length() && Character.digit(s.charAt(j), 16) >= 0) j++;
                        ok = j > i + 3 && j < s.length() && s.charAt(j) == '}';
                    } else {
                        ok = isHex(s, i + 2, 4);
                    }
                }
                if (!ok) {
                    errors.add("Error at " + curLine + ":" + curCol
                            + " Invalid or unexpected token: invalid escape sequence");
                }
                i++;
                curCol++;
                if (n == '\n') { curLine++; curCol = 0; }
                else if (n == '\r') {
                    if (i + 1 < s.length() && s.charAt(i + 1) == '\n') i++;
                    curLine++; curCol = 0;
                }
            }
            curCol++;
        }
    }

    private static boolean isHex(String s, int from, int count) {
        if (from + count > s.length()) return false;
        for (int k = 0; k < count; k++) {
            if (Character.digit(s.charAt(from + k), 16) < 0) return false;
        }
        return true;
    }

    private static String shorten(String s) {
        return s.replace("\r", "\\r").replace("\n", "\\n");
    }
}