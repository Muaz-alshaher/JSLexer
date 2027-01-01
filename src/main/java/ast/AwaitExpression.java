
package ast;

public class AwaitExpression extends ASTNode {

    private final ASTNode argument;

    public AwaitExpression(ASTNode argument) {
        this.argument = argument;
    }

    public ASTNode getArgument() {
        return argument;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("AwaitExpression\n");

        sb.append(indent).append("  argument:\n");
        sb.append(argument.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
