
package ast;

public class ContinueStatement extends ASTNode {

    private final Identifier label;

    public ContinueStatement(Identifier label) {
        this.label = label;
    }

    public Identifier getLabel() {
        return label;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("ContinueStatement\n");

        if (label != null) {
            sb.append(indent).append("  label:\n");
            sb.append(label.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
