
package ast;

public class CatchClause extends ASTNode {

    private final Identifier param;
    private final BlockStatement body;

    public CatchClause(
            Identifier param,
            BlockStatement body
    ) {
        this.param = param;
        this.body = body;
    }

    public Identifier getParam() {
        return param;
    }

    public BlockStatement getBody() {
        return body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("CatchClause\n");

        if (param != null) {
            sb.append(indent).append("  param:\n");
            sb.append(param.prettyPrint(indent + "    "));
        }

        sb.append(indent).append("  body:\n");
        sb.append(body.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
