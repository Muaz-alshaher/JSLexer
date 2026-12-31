
package ast;

public class Literal extends ASTNode {

    private final Object value;
    private final String type;

    public Literal(Object value, String type) {
        this.value = value;
        this.type = type;
    }

    public Object getValue() {
        return value;
    }

    public String getType() {
        return type;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "Literal (" + type + "): "
                + value + "\n";
    }
}
