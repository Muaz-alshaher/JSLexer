
package ast;

public class MemberExpression extends ASTNode {

    private final ASTNode object;
    private final ASTNode property;
    private final boolean computed;

    public MemberExpression(
            ASTNode object,
            ASTNode property,
            boolean computed
    ) {
        this.object = object;
        this.property = property;
        this.computed = computed;
    }

    public ASTNode getObject() {
        return object;
    }

    public ASTNode getProperty() {
        return property;
    }

    public boolean isComputed() {
        return computed;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("MemberExpression");
        sb.append(computed ? " [computed]\n" : " [non-computed]\n");

        sb.append(indent).append("  object:\n");
        sb.append(object.prettyPrint(indent + "    "));

        sb.append(indent).append("  property:\n");
        sb.append(property.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
