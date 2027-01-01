
package ast;

public class TaggedTemplateExpression extends ASTNode {

    private final ASTNode tag;
    private final ASTNode quasi;

    public TaggedTemplateExpression(ASTNode tag, ASTNode quasi) {
        this.tag = tag;
        this.quasi = quasi;
    }

    public ASTNode getTag() {
        return tag;
    }

    public ASTNode getQuasi() {
        return quasi;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("TaggedTemplateExpression\n");

        sb.append(indent).append("  tag:\n");
        sb.append(tag.prettyPrint(indent + "    "));

        sb.append(indent).append("  quasi:\n");
        sb.append(quasi.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
