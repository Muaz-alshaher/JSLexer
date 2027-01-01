
import ast.*;

import java.util.List;

public class ASTControlFlowTest {

    public static void main(String[] args) {

        // function add(a, b) { return a; }
        FunctionDeclaration function = new FunctionDeclaration(
                new Identifier("add"),

                List.of(
                        new Identifier("a"),
                        new Identifier("b")
                ),

                new BlockStatement(
                        List.of(
                                new ReturnStatement(
                                        new Identifier("a")
                                )
                        )
                ),

                false
        );

        // if (x) { return 1; } else { return 0; }
        IfStatement ifStatement = new IfStatement(
                new Identifier("x"),

                new BlockStatement(
                        List.of(
                                new ReturnStatement(
                                        new Literal(1, "INTEGER")
                                )
                        )
                ),

                new BlockStatement(
                        List.of(
                                new ReturnStatement(
                                        new Literal(0, "INTEGER")
                                )
                        )
                )
        );

        // while (x) { return; }
        WhileStatement whileStatement = new WhileStatement(
                new Identifier("x"),
                new BlockStatement(
                        List.of(
                                new ReturnStatement(null)
                        )
                )
        );

        // for (let i = 0; i < 10; i++) {}
        ForStatement forStatement = new ForStatement(
                new VariableDeclaration(
                        "let",
                        List.of(
                                new VariableDeclarator(
                                        new Identifier("i"),
                                        new Literal(0, "INTEGER")
                                )
                        )
                ),
                new Identifier("condition"),
                new Identifier("update"),
                new BlockStatement(List.of())
        );

        Program program = new Program(
                List.of(
                        function,
                        ifStatement,
                        whileStatement,
                        forStatement
                )
        );

        System.out.println(program);
    }
}
