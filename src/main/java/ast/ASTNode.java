
package ast;

public abstract class ASTNode {

    /**
     * Prints the AST node and its children
     * using the provided indentation.
     */
    public abstract String prettyPrint(String indent);

    @Override
    public String toString() {
        return prettyPrint("");
    }
}
