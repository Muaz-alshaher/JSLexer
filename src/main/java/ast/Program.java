
package ast;

import java.util.List;

public class Program extends ASTNode {

    private final List<ASTNode> statements;

    public Program(List<ASTNode> statements) {
        this.statements = statements;
    }

    public List<ASTNode> getStatements() {
        return statements;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("Program\n");
        sb.append(indent).append("  body:\n");

        for (ASTNode statement : statements) {
            sb.append(statement.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
