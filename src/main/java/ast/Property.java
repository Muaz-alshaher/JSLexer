
package ast;

public class Property extends ASTNode {

    private final ASTNode key;
    private final ASTNode value;
    private final String kind;
    private final boolean computed;
    private final boolean method;
    private final boolean shorthand;

    public Property(
            ASTNode key,
            ASTNode value,
            String kind,
            boolean computed,
            boolean method,
            boolean shorthand
    ) {
        this.key = key;
        this.value = value;
        this.kind = kind;
        this.computed = computed;
        this.method = method;
        this.shorthand = shorthand;
    }

    public ASTNode getKey() {
        return key;
    }

    public ASTNode getValue() {
        return value;
    }

    public String getKind() {
        return kind;
    }

    public boolean isComputed() {
        return computed;
    }

    public boolean isMethod() {
        return method;
    }

    public boolean isShorthand() {
        return shorthand;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("Property [")
                .append(kind).append("]\n");

        sb.append(indent).append("  key:\n");
        sb.append(key.prettyPrint(indent + "    "));

        if (value != null) {
            sb.append(indent).append("  value:\n");
            sb.append(value.prettyPrint(indent + "    "));
        }

        sb.append(indent).append("  computed: ")
                .append(computed).append("\n");

        sb.append(indent).append("  method: ")
                .append(method).append("\n");

        sb.append(indent).append("  shorthand: ")
                .append(shorthand).append("\n");

        return sb.toString();
    }
}
