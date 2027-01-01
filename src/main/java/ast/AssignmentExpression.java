
package ast;

public class AssignmentExpression extends ASTNode {

    private final String operator;
    private final ASTNode left;
    private final ASTNode right;

    public AssignmentExpression(
            String operator,
            ASTNode left,
            ASTNode right
    ) {
        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    public String getOperator() {
        return operator;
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

        sb.append(indent)
                .append("AssignmentExpression [")
                .append(operator)
                .append("]\n");

        sb.append(indent).append("  left:\n");
        sb.append(left.prettyPrint(indent + "    "));

        sb.append(indent).append("  right:\n");
        sb.append(right.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
