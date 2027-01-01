
package ast;

public class WhileStatement extends ASTNode {

    private final ASTNode test;
    private final ASTNode body;

    public WhileStatement(ASTNode test, ASTNode body) {
        this.test = test;
        this.body = body;
    }

    public ASTNode getTest() {
        return test;
    }

    public ASTNode getBody() {
        return body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("WhileStatement\n");

        sb.append(indent).append("  test:\n");
        sb.append(test.prettyPrint(indent + "    "));

        sb.append(indent).append("  body:\n");
        sb.append(body.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
