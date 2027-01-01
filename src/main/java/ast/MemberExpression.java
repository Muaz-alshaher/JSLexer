
package ast;

public class MemberExpression extends ASTNode {

    private final ASTNode object;
    private final ASTNode property;
    private final boolean computed;
    private final boolean optional;

    public MemberExpression(
            ASTNode object,
            ASTNode property,
            boolean computed
    ) {
        this(object, property, computed, false);
    }

    public MemberExpression(
            ASTNode object,
            ASTNode property,
            boolean computed,
            boolean optional
    ) {
        this.object = object;
        this.property = property;
        this.computed = computed;
        this.optional = optional;
    }

    public boolean isOptional() {
        return optional;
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

        sb.append(indent)
                .append("MemberExpression")
                .append(" [computed=")
                .append(computed)
                .append(", optional=")
                .append(optional)
                .append("]\n");

        sb.append(indent).append("  object:\n");
        sb.append(object.prettyPrint(indent + "    "));

        sb.append(indent).append("  property:\n");
        sb.append(property.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
