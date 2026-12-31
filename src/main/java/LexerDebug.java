
import org.antlr.v4.runtime.*;

public class LexerDebug {
    public static void main(String[] args) {
        String source = "let x = \"hello\";";

        JSLexer lexer = new JSLexer(
                CharStreams.fromString(source)
        );

        Token token;

        while ((token = lexer.nextToken()).getType()
                != Token.EOF) {

            System.out.printf(
                    "Text: %-10s | Type: %-20s | ID: %d%n",
                    token.getText(),
                    lexer.getVocabulary()
                            .getSymbolicName(token.getType()),



                    token.getType()
            );
        }
    }
}
