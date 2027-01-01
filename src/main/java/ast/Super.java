package ast;

public class Super extends ASTNode {

    @Override
    public String prettyPrint(String indent) {
        return indent + "Super\n";
    }
}