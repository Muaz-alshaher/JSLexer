
package ast;

public class YieldExpression extends ASTNode {

    private final ASTNode argument;
    private final boolean delegate;

    public YieldExpression(ASTNode argument, boolean delegate) {
        this.argument = argument;
        this.delegate = delegate;
    }

    public ASTNode getArgument() {
        return argument;
    }

    public boolean isDelegate() {
        return delegate;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("YieldExpression");
        if (delegate) sb.append(" [delegate]");
        sb.append("\n");

        if (argument != null) {
            sb.append(indent).append("  argument:\n");
            sb.append(argument.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
