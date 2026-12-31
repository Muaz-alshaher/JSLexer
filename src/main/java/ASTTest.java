
import ast.*;

import java.util.List;

public class ASTTest {

    public static void main(String[] args) {

        ASTNode declaration = new VariableDeclaration(
                "let",
                List.of(
                        new VariableDeclarator(
                                new Identifier("x"),
                                new Literal(10, "INTEGER")
                        ),
                        new VariableDeclarator(
                                new Identifier("y"),
                                new Literal(20, "INTEGER")
                        )
                )
        );

        Program program = new Program(
                List.of(declaration)
        );

        System.out.println(program);
    }
}
