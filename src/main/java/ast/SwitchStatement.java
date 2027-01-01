
package ast;

import java.util.List;

public class SwitchStatement extends ASTNode {

    private final ASTNode discriminant;
    private final List<ASTNode> cases;

    public SwitchStatement(
            ASTNode discriminant,
            List<ASTNode> cases
    ) {
        this.discriminant = discriminant;
        this.cases = cases;
    }

    public ASTNode getDiscriminant() {
        return discriminant;
    }

    public List<ASTNode> getCases() {
        return cases;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("SwitchStatement\n");

        sb.append(indent).append("  discriminant:\n");
        sb.append(discriminant.prettyPrint(indent + "    "));

        sb.append(indent).append("  cases:\n");
        for (ASTNode switchCase : cases) {
            sb.append(switchCase.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
