
package ast;

public class UnaryExpression extends ASTNode {

    private final String operator;
    private final ASTNode argument;

    public UnaryExpression(
            String operator,
            ASTNode argument
    ) {
        this.operator = operator;
        this.argument = argument;
    }

    public String getOperator() {
        return operator;
    }

    public ASTNode getArgument() {
        return argument;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent)
                .append("UnaryExpression [")
                .append(operator)
                .append("]\n");

        sb.append(indent).append("  argument:\n");
        sb.append(argument.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
