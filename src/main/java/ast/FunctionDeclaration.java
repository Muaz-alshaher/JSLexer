
package ast;

import java.util.List;

public class FunctionDeclaration extends ASTNode {

    private final Identifier id;
    private final List<ASTNode> params;
    private final BlockStatement body;
    private final boolean isAsync;
    private final boolean generator;

    public FunctionDeclaration(
            Identifier id,
            List<ASTNode> params,
            BlockStatement body,
            boolean isAsync
    ) {
        this(id, params, body, isAsync, false);
    }

    public FunctionDeclaration(
            Identifier id,
            List<ASTNode> params,
            BlockStatement body,
            boolean isAsync,
            boolean generator
    ) {
        this.id = id;
        this.params = params;
        this.body = body;
        this.isAsync = isAsync;
        this.generator = generator;
    }

    public boolean isGenerator() {
        return generator;
    }

    public Identifier getId() {
        return id;
    }

    public List<ASTNode> getParams() {
        return params;
    }

    public BlockStatement getBody() {
        return body;
    }

    public boolean isAsync() {
        return isAsync;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("FunctionDeclaration");

        if (isAsync) {
            sb.append(" [async]");
        }
        if (generator) {
            sb.append(" [generator]");
        }
        sb.append("\n");

        sb.append(indent).append("  id:\n");
        sb.append(id.prettyPrint(indent + "    "));

        sb.append(indent).append("  params:\n");

        for (ASTNode param : params) {
            sb.append(param.prettyPrint(indent + "    "));
        }

        sb.append(indent).append("  body:\n");
        sb.append(body.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
