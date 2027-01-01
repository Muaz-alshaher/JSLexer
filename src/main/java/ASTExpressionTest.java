
import ast.*;

import java.util.List;

public class ASTExpressionTest {

    public static void main(String[] args) {

        // a + b
        BinaryExpression binary = new BinaryExpression(
                "+",
                new Identifier("a"),
                new Identifier("b")
        );

        // x && y
        LogicalExpression logical = new LogicalExpression(
                "&&",
                new Identifier("x"),
                new Identifier("y")
        );

        // -number
        UnaryExpression unary = new UnaryExpression(
                "-",
                new Identifier("number")
        );

        // x += 10
        AssignmentExpression assignment = new AssignmentExpression(
                "+=",
                new Identifier("x"),
                new Literal(10, "INTEGER")
        );

        Program program = new Program(
                List.of(
                        new ExpressionStatement(binary),
                        new ExpressionStatement(logical),
                        new ExpressionStatement(unary),
                        new ExpressionStatement(assignment)
                )
        );

        System.out.println(program);
    }
}
