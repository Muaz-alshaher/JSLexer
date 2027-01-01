
import ast.*;

import java.util.List;

public class ASTCallTest {

    public static void main(String[] args) {

        // add(10, 20)
        CallExpression call = new CallExpression(
                new Identifier("add"),
                List.of(
                        new Literal(10, "INTEGER"),
                        new Literal(20, "INTEGER")
                )
        );

        // user.name
        MemberExpression member = new MemberExpression(
                new Identifier("user"),
                new Identifier("name"),
                false
        );

        // array[0]
        MemberExpression computedMember = new MemberExpression(
                new Identifier("array"),
                new Literal(0, "INTEGER"),
                true
        );

        // [10, 20, 30]
        ArrayExpression array = new ArrayExpression(
                List.of(
                        new Literal(10, "INTEGER"),
                        new Literal(20, "INTEGER"),
                        new Literal(30, "INTEGER")
                )
        );

        // await fetchData()
        AwaitExpression await = new AwaitExpression(
                new CallExpression(
                        new Identifier("fetchData"),
                        List.of()
                )
        );

        Program program = new Program(
                List.of(
                        new ExpressionStatement(call),
                        new ExpressionStatement(member),
                        new ExpressionStatement(computedMember),
                        new ExpressionStatement(array),
                        new ExpressionStatement(await)
                )
        );

        System.out.println(program);
    }
}
