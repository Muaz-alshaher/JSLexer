
package ast;

public class VariableDeclarator extends ASTNode {

    private final ASTNode id;
    private final ASTNode initializer;

    public VariableDeclarator(ASTNode id, ASTNode initializer) {
        this.id = id;
        this.initializer = initializer;
    }

    public ASTNode getId() {
        return id;
    }

    public ASTNode getInitializer() {
        return initializer;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("VariableDeclarator\n");

        sb.append(indent).append("  id:\n");
        sb.append(id.prettyPrint(indent + "    "));

        if (initializer != null) {
            sb.append(indent).append("  init:\n");
            sb.append(initializer.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }

}
