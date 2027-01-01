
package ast;

public class IfStatement extends ASTNode {

    private final ASTNode test;
    private final ASTNode consequent;
    private final ASTNode alternate;

    public IfStatement(
            ASTNode test,
            ASTNode consequent,
            ASTNode alternate
    ) {
        this.test = test;
        this.consequent = consequent;
        this.alternate = alternate;
    }

    public ASTNode getTest() {
        return test;
    }

    public ASTNode getConsequent() {
        return consequent;
    }

    public ASTNode getAlternate() {
        return alternate;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("IfStatement\n");

        sb.append(indent).append("  test:\n");
        sb.append(test.prettyPrint(indent + "    "));

        sb.append(indent).append("  consequent:\n");
        sb.append(consequent.prettyPrint(indent + "    "));

        if (alternate != null) {
            sb.append(indent).append("  alternate:\n");
            sb.append(alternate.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
