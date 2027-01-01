
package ast;

import java.util.List;

public class CallExpression extends ASTNode {

    private final ASTNode callee;
    private final List<ASTNode> arguments;
    private final boolean optional;

    public CallExpression(
            ASTNode callee,
            List<ASTNode> arguments
    ) {
        this(callee, arguments, false);
    }

    public CallExpression(
            ASTNode callee,
            List<ASTNode> arguments,
            boolean optional
    ) {
        this.callee = callee;
        this.arguments = arguments;
        this.optional = optional;
    }

    public boolean isOptional() {
        return optional;
    }

    public ASTNode getCallee() {
        return callee;
    }

    public List<ASTNode> getArguments() {
        return arguments;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent)
                .append("CallExpression")
                .append(" [optional=")
                .append(optional)
                .append("]\n");

        sb.append(callee.prettyPrint(indent + "  "));

        sb.append(indent).append("CallExpression\n");

        sb.append(indent).append("  callee:\n");
        sb.append(callee.prettyPrint(indent + "    "));

        sb.append(indent).append("  arguments:\n");

        for (ASTNode argument : arguments) {
            sb.append(argument.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
