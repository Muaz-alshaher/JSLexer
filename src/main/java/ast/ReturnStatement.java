
package ast;

public class ReturnStatement extends ASTNode {

    private final ASTNode argument;

    public ReturnStatement(ASTNode argument) {
        this.argument = argument;
    }

    public ASTNode getArgument() {
        return argument;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("ReturnStatement\n");

        if (argument != null) {
            sb.append(indent).append("  argument:\n");
            sb.append(argument.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
