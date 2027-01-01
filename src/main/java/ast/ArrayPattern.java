
package ast;

import java.util.List;

public class ArrayPattern extends ASTNode {

    private final List<ASTNode> elements;

    public ArrayPattern(List<ASTNode> elements) {
        this.elements = elements;
    }

    public List<ASTNode> getElements() {
        return elements;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("ArrayPattern\n");

        for (ASTNode element : elements) {
            if (element == null) {
                sb.append(indent).append("  null\n");
            } else {
                sb.append(element.prettyPrint(indent + "  "));
            }
        }

        return sb.toString();
    }
}
