
package ast;

import java.util.List;

public class BlockStatement extends ASTNode {

    private final List<ASTNode> statements;

    public BlockStatement(List<ASTNode> statements) {
        this.statements = statements;
    }

    public List<ASTNode> getStatements() {
        return statements;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("BlockStatement\n");
        sb.append(indent).append("  body:\n");

        for (ASTNode statement : statements) {
            sb.append(statement.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
