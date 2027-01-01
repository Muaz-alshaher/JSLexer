
package ast;

public class UpdateExpression extends ASTNode {

    private final String operator;
    private final ASTNode argument;
    private final boolean prefix;

    public UpdateExpression(
            String operator,
            ASTNode argument,
            boolean prefix
    ) {
        this.operator = operator;
        this.argument = argument;
        this.prefix = prefix;
    }

    public String getOperator() {
        return operator;
    }

    public ASTNode getArgument() {
        return argument;
    }

    public boolean isPrefix() {
        return prefix;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("UpdateExpression [")
                .append(operator).append("]\n");

        sb.append(indent).append("  prefix: ")
                .append(prefix).append("\n");

        sb.append(indent).append("  argument:\n");
        sb.append(argument.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
