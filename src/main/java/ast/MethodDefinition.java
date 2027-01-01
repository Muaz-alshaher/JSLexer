
package ast;

public class MethodDefinition extends ASTNode {

    private final ASTNode key;
    private final FunctionExpression value;
    private final String kind;
    private final boolean computed;
    private final boolean isStatic;

    public MethodDefinition(
            ASTNode key,
            FunctionExpression value,
            String kind,
            boolean computed,
            boolean isStatic
    ) {
        this.key = key;
        this.value = value;
        this.kind = kind;
        this.computed = computed;
        this.isStatic = isStatic;
    }

    public ASTNode getKey() {
        return key;
    }

    public FunctionExpression getValue() {
        return value;
    }

    public String getKind() {
        return kind;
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

        sb.append(indent).append("MethodDefinition [")
                .append(kind).append("]\n");

        sb.append(indent).append("  key:\n");
        sb.append(key.prettyPrint(indent + "    "));

        sb.append(indent).append("  value:\n");
        sb.append(value.prettyPrint(indent + "    "));

        sb.append(indent).append("  computed: ")
                .append(computed).append("\n");

        sb.append(indent).append("  static: ")
                .append(isStatic).append("\n");

        return sb.toString();
    }
}
