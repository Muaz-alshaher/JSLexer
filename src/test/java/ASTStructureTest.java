import ast.ASTNode;

import org.antlr.v4.runtime.*;
import org.junit.jupiter.api.Test;

public class ASTStructureTest {

    @Test
    void testAstStructure() {

        String source = "let result = a + b * c;";

        JSLexer lexer = new JSLexer(
                CharStreams.fromString(source)
        );

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        JSParser parser = new JSParser(tokens);

        JSParser.ProgContext tree = parser.prog();

        ASTBuilderVisitor visitor = new ASTBuilderVisitor();

        ASTNode ast = visitor.visit(tree);

        ast.prettyPrint("");

    }
}

