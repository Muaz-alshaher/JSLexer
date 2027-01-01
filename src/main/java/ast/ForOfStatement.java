
package ast;

public class ForOfStatement extends ASTNode {

    private final ASTNode left;
    private final ASTNode right;
    private final ASTNode body;
    private final boolean isAwait;

    public ForOfStatement(
            ASTNode left,
            ASTNode right,
            ASTNode body,
            boolean isAwait
    ) {
        this.left = left;
        this.right = right;
        this.body = body;
        this.isAwait = isAwait;
    }

    public ASTNode getLeft() {
        return left;
    }

    public ASTNode getRight() {
        return right;
    }

    public ASTNode getBody() {
        return body;
    }

    public boolean isAwait() {
        return isAwait;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("ForOfStatement");

        if (isAwait) sb.append(" [await]");
        sb.append("\n");

        sb.append(indent).append("  left:\n");
        sb.append(left.prettyPrint(indent + "    "));

        sb.append(indent).append("  right:\n");
        sb.append(right.prettyPrint(indent + "    "));

        sb.append(indent).append("  body:\n");
        sb.append(body.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
