
package ast;

public class DoWhileStatement extends ASTNode {

    private final ASTNode body;
    private final ASTNode test;

    public DoWhileStatement(ASTNode body, ASTNode test) {
        this.body = body;
        this.test = test;
    }

    public ASTNode getBody() {
        return body;
    }

    public ASTNode getTest() {
        return test;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("DoWhileStatement\n");

        sb.append(indent).append("  body:\n");
        sb.append(body.prettyPrint(indent + "    "));

        sb.append(indent).append("  test:\n");
        sb.append(test.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
