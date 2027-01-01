
package ast;

public class ClassExpression extends ASTNode {

    private final Identifier id;
    private final ASTNode superClass;
    private final ClassBody body;

    public ClassExpression(
            Identifier id,
            ASTNode superClass,
            ClassBody body
    ) {
        this.id = id;
        this.superClass = superClass;
        this.body = body;
    }

    public Identifier getId() {
        return id;
    }

    public ASTNode getSuperClass() {
        return superClass;
    }

    public ClassBody getBody() {
        return body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("ClassExpression\n");

        if (id != null) {
            sb.append(indent).append("  id:\n");
            sb.append(id.prettyPrint(indent + "    "));
        }

        if (superClass != null) {
            sb.append(indent).append("  superClass:\n");
            sb.append(superClass.prettyPrint(indent + "    "));
        }

        sb.append(indent).append("  body:\n");
        sb.append(body.prettyPrint(indent + "    "));

        return sb.toString();
    }
}
