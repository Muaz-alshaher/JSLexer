
package ast;

import java.util.List;

public class VariableDeclaration extends ASTNode {

    private final String kind;
    private final List<ASTNode> declarations;

    public VariableDeclaration(String kind, List<ASTNode> declarations) {
        this.kind = kind;
        this.declarations = declarations;
    }

    public String getKind() {
        return kind;
    }

    public List<ASTNode> getDeclarations() {
        return declarations;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent)
                .append("VariableDeclaration [")
                .append(kind)
                .append("]\n");
        sb.append(indent).append("  declarations:\n");

        for (ASTNode declaration : declarations) {
            sb.append(declaration.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
