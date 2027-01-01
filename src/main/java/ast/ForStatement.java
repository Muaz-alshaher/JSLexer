
package ast;

public class ForStatement extends ASTNode {

    private final ASTNode init;
    private final ASTNode test;
    private final ASTNode update;
    private final ASTNode body;

    public ForStatement(
            ASTNode init,
            ASTNode test,
            ASTNode update,
            ASTNode body
    ) {
        this.init = init;
        this.test = test;
        this.update = update;
        this.body = body;
    }

    public ASTNode getInit() {
        return init;
    }

    public ASTNode getTest() {
        return test;
    }

    public ASTNode getUpdate() {
        return update;
    }

    public ASTNode getBody() {
        return body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("ForStatement\n");

        if (init != null) {
            sb.append(indent).append("  init:\n");
            sb.append(init.prettyPrint(indent + "    "));
        }

        if (test != null) {
            sb.append(indent).append("  test:\n");
            sb.append(test.prettyPrint(indent + "    "));
        }

        if (update != null) {
            sb.append(indent).append("  update:\n");
            sb.append(update.prettyPrint(indent + "    "));
        }

        sb.append(indent).append("  body:\n");
        sb.append(body.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
