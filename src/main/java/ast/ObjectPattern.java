
package ast;

import java.util.List;

public class ObjectPattern extends ASTNode {

    private final List<ASTNode> properties;

    public ObjectPattern(List<ASTNode> properties) {
        this.properties = properties;
    }

    public List<ASTNode> getProperties() {
        return properties;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("ObjectPattern\n");

        for (ASTNode property : properties) {
            sb.append(property.prettyPrint(indent + "  "));
        }

        return sb.toString();
    }
}
