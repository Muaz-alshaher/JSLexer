
package ast;

public class AssignmentPattern extends ASTNode {

    private final ASTNode left;
    private final ASTNode right;

    public AssignmentPattern(ASTNode left, ASTNode right) {
        this.left = left;
        this.right = right;
    }

    public ASTNode getLeft() {
        return left;
    }

    public ASTNode getRight() {
        return right;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("AssignmentPattern\n");

        sb.append(indent).append("  left:\n");
        sb.append(left.prettyPrint(indent + "    "));

        sb.append(indent).append("  right:\n");
        sb.append(right.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
