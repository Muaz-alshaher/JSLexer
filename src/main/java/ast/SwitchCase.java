
package ast;

import java.util.List;

public class SwitchCase extends ASTNode {

    private final ASTNode test;
    private final List<ASTNode> consequent;

    public SwitchCase(
            ASTNode test,
            List<ASTNode> consequent
    ) {
        this.test = test;
        this.consequent = consequent;
    }

    public ASTNode getTest() {
        return test;
    }

    public List<ASTNode> getConsequent() {
        return consequent;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent);

        if (test == null) {
            sb.append("SwitchCase [default]\n");
        } else {
            sb.append("SwitchCase\n");
            sb.append(indent).append("  test:\n");
            sb.append(test.prettyPrint(indent + "    "));
        }

        sb.append(indent).append("  consequent:\n");

        for (ASTNode statement : consequent) {
            sb.append(statement.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
