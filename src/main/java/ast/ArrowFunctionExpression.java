
package ast;

import java.util.List;

public class ArrowFunctionExpression extends ASTNode {

    private final List<ASTNode> params;
    private final ASTNode body;
    private final boolean isAsync;

    public ArrowFunctionExpression(
            List<ASTNode> params,
            ASTNode body,
            boolean isAsync
    ) {
        this.params = params;
        this.body = body;
        this.isAsync = isAsync;
    }

    public List<ASTNode> getParams() {
        return params;
    }

    public ASTNode getBody() {
        return body;
    }

    public boolean isAsync() {
        return isAsync;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("ArrowFunctionExpression");
        if (isAsync) sb.append(" [async]");
        sb.append("\n");

        sb.append(indent).append("  params:\n");
        for (ASTNode param : params) {
            sb.append(param.prettyPrint(indent + "    "));
        }

        sb.append(indent).append("  body:\n");
        sb.append(body.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
