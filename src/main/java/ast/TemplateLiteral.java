
package ast;

import java.util.List;

public class TemplateLiteral extends ASTNode {

    private final List<String> quasis;
    private final List<ASTNode> expressions;

    public TemplateLiteral(
            List<String> quasis,
            List<ASTNode> expressions
    ) {
        this.quasis = quasis;
        this.expressions = expressions;
    }

    public List<String> getQuasis() {
        return quasis;
    }

    public List<ASTNode> getExpressions() {
        return expressions;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("TemplateLiteral\n");

        sb.append(indent).append("  quasis:\n");
        for (String quasi : quasis) {
            sb.append(indent).append("    ")
                    .append(quasi).append("\n");
        }

        sb.append(indent).append("  expressions:\n");
        for (ASTNode expression : expressions) {
            sb.append(expression.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
