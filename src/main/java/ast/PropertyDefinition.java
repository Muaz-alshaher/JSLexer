
package ast;

public class PropertyDefinition extends ASTNode {

    private final ASTNode key;
    private final ASTNode value;
    private final boolean computed;
    private final boolean isStatic;

    public PropertyDefinition(
            ASTNode key,
            ASTNode value,
            boolean computed,
            boolean isStatic
    ) {
        this.key = key;
        this.value = value;
        this.computed = computed;
        this.isStatic = isStatic;
    }

    public ASTNode getKey() {
        return key;
    }

    public ASTNode getValue() {
        return value;
    }

    public boolean isComputed() {
        return computed;
    }

    public boolean isStatic() {
        return isStatic;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("PropertyDefinition\n");

        sb.append(indent).append("  key:\n");
        sb.append(key.prettyPrint(indent + "    "));

        if (value != null) {
            sb.append(indent).append("  value:\n");
            sb.append(value.prettyPrint(indent + "    "));
        }

        sb.append(indent).append("  computed: ")
                .append(computed).append("\n");

        sb.append(indent).append("  static: ")
                .append(isStatic).append("\n");

        return sb.toString();
    }
}
