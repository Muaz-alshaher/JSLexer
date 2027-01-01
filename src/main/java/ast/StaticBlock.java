package ast;

import java.util.List;

public class StaticBlock extends ASTNode {

    private final List<ASTNode> statements;

    public StaticBlock(List<ASTNode> statements) {
        this.statements = statements;
    }

    public List<ASTNode> getStatements() {
        return statements;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("StaticBlock\n");

        for (ASTNode statement : statements) {
            sb.append(statement.prettyPrint(indent + "  "));
        }

        return sb.toString();
    }
}