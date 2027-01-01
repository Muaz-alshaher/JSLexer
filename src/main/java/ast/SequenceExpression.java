package ast;

import java.util.List;

public class SequenceExpression extends ASTNode {

    private final List<ASTNode> expressions;

    public SequenceExpression(List<ASTNode> expressions) {
        this.expressions = expressions;
    }

    public List<ASTNode> getExpressions() {
        return expressions;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();
        sb.append(indent).append("SequenceExpression\n");

        for (ASTNode expression : expressions) {
            sb.append(expression.prettyPrint(indent + "  "));
        }

        return sb.toString();
    }
}