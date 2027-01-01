
package ast;

public class ForInStatement extends ASTNode {

    private final ASTNode left;
    private final ASTNode right;
    private final ASTNode body;

    public ForInStatement(
            ASTNode left,
            ASTNode right,
            ASTNode body
    ) {
        this.left = left;
        this.right = right;
        this.body = body;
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

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("ForInStatement\n");

        sb.append(indent).append("  left:\n");
        sb.append(left.prettyPrint(indent + "    "));

        sb.append(indent).append("  right:\n");
        sb.append(right.prettyPrint(indent + "    "));

        sb.append(indent).append("  body:\n");
        sb.append(body.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
