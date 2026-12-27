import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.ATNConfigSet;
import org.antlr.v4.runtime.atn.PredictionMode;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.BitSet;
import java.util.List;

public class AmbiguityTest {

    private record TestCase(String name, String source) {}

    private static final List<TestCase> TESTS = List.of(
            new TestCase("multiplication before addition", "3 * 2 + 1;"),
            new TestCase("right-associative exponentiation", "2 ** 3 ** 2;"),
            new TestCase("left-associative subtraction", "10 - 4 - 2;"),
            new TestCase("right-associative assignment", "a = b = 3;"),
            new TestCase("logical AND before OR", "a || b && c;"),
            new TestCase("right-associative ternary", "a ? 1 : b ? 2 : 3;"),
            new TestCase("member/index/call chain", "obj.items[0].run(x).value;"),
            new TestCase("nested calls", "outer(inner(1), other(2));"),
            new TestCase("arrow expression body", "const double = x => x * 2;"),
            new TestCase("arrow block body", "const f = (x) => { return x; };"),
            new TestCase("async arrow", "const f = async (x) => await work(x);"),
            new TestCase("function expression", "const f = function named(x) { return x; };"),
            new TestCase("object literal", "const obj = {a: 1, b(x) { return x; }, get c() { return 2; }};"),
            new TestCase("destructuring declaration", "const {name, age: years} = person;"),
            new TestCase("array holes and spread", "const values = [1, , ...items];"),
            new TestCase("if/else nearest-if binding", "if (a) if (b) x(); else y();"),
            new TestCase("for loop", "for (let i = 0; i < 3; i++) { work(i); }"),
            new TestCase("for-of loop", "for (const item of items) { use(item); }"),
            new TestCase("class methods and fields", "class Box extends Base { value = 1; getValue() { return this.value; } }"),
            new TestCase("template substitution", "const text = `value: ${item + 1}`;"),
            new TestCase("nullish with parentheses", "const x = (a ?? b) || c;"),
            new TestCase("optional chaining", "const x = user?.profile?.name;"),
            new TestCase("new expression", "const x = new Factory().create(1);"),
            new TestCase("try/catch/finally", "try { run(); } catch (e) { log(e); } finally { done(); }")
    );

    private static final class AmbiguityListener extends BaseErrorListener {
        private final CommonTokenStream tokens;
        private int ambiguityCount;
        private int syntaxErrorCount;

        AmbiguityListener(CommonTokenStream tokens) { this.tokens = tokens; }

        @Override
        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                int line, int column, String msg, RecognitionException e) {
            syntaxErrorCount++;
            System.out.printf("  SYNTAX ERROR %d:%d - %s%n", line, column + 1, msg);
        }

        @Override
        public void reportAmbiguity(Parser recognizer, DFA dfa, int startIndex, int stopIndex,
                                    boolean exact, BitSet ambigAlts, ATNConfigSet configs) {
            ambiguityCount++;
            Token start = tokenAt(startIndex);
            Token stop = tokenAt(stopIndex);
            String alts = ambigAlts == null ? "(see configurations)" : ambigAlts.toString();
            System.out.printf("  AMBIGUITY %d:%d-%d:%d; exact=%s; alternatives=%s%n",
                    start.getLine(), start.getCharPositionInLine() + 1,
                    stop.getLine(), stop.getCharPositionInLine() + 1, exact, alts);
        }

        private Token tokenAt(int index) {
            List<Token> all = tokens.getTokens();
            if (all.isEmpty()) return new CommonToken(Token.EOF);
            return all.get(Math.max(0, Math.min(index, all.size() - 1)));
        }

        int ambiguities() { return ambiguityCount; }
        int syntaxErrors() { return syntaxErrorCount; }
    }

    public static void main(String[] args) {
        int failed = 0;
        for (int i = 0; i < TESTS.size(); i++) {
            TestCase test = TESTS.get(i);
            System.out.printf("%n[%02d] %s%nINPUT: %s%n", i + 1, test.name(), test.source());

            JSLexer lexer = new JSLexer(CharStreams.fromString(test.source()));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            tokens.fill();
            tokens.seek(0);

            JSParser parser = new JSParser(tokens);
            parser.removeErrorListeners();
            AmbiguityListener listener = new AmbiguityListener(tokens);
            parser.addErrorListener(listener);
            parser.getInterpreter().setPredictionMode(PredictionMode.LL_EXACT_AMBIG_DETECTION);

            ParseTree tree = parser.program();
            boolean passed = listener.ambiguities() == 0 && listener.syntaxErrors() == 0
                    && parser.getNumberOfSyntaxErrors() == 0;
            System.out.println("RESULT: " + (passed ? "PASS" : "FAIL"));
            if (!passed) {
                failed++;
                System.out.println("TREE: " + tree.toStringTree(parser));
            }
        }
        System.out.printf("%nSUMMARY: %d passed, %d failed, %d total%n",
                TESTS.size() - failed, failed, TESTS.size());
        if (failed > 0) System.exit(1);
    }
}
