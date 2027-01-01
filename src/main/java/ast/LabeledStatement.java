
package ast;

public class LabeledStatement extends ASTNode {

    private final Identifier label;
    private final ASTNode body;

    public LabeledStatement(
            Identifier label,
            ASTNode body
    ) {
        this.label = label;
        this.body = body;
    }

    public Identifier getLabel() {
        return label;
    }

    public ASTNode getBody() {
        return body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("LabeledStatement\n");

        sb.append(indent).append("  label:\n");
        sb.append(label.prettyPrint(indent + "    "));

        sb.append(indent).append("  body:\n");
        sb.append(body.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
