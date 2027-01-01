
package ast;

import java.util.List;

public class ClassBody extends ASTNode {

    private final List<ASTNode> body;

    public ClassBody(List<ASTNode> body) {
        this.body = body;
    }

    public List<ASTNode> getBody() {
        return body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("ClassBody\n");

        for (ASTNode member : body) {
            sb.append(member.prettyPrint(indent + "  "));
        }

        return sb.toString();
    }
}
