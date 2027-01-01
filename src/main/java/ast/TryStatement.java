
package ast;

public class TryStatement extends ASTNode {

    private final BlockStatement block;
    private final CatchClause handler;
    private final BlockStatement finalizer;

    public TryStatement(
            BlockStatement block,
            CatchClause handler,
            BlockStatement finalizer
    ) {
        this.block = block;
        this.handler = handler;
        this.finalizer = finalizer;
    }

    public BlockStatement getBlock() {
        return block;
    }

    public CatchClause getHandler() {
        return handler;
    }

    public BlockStatement getFinalizer() {
        return finalizer;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent).append("TryStatement\n");

        sb.append(indent).append("  block:\n");
        sb.append(block.prettyPrint(indent + "    "));

        if (handler != null) {
            sb.append(indent).append("  handler:\n");
            sb.append(handler.prettyPrint(indent + "    "));
        }

        if (finalizer != null) {
            sb.append(indent).append("  finalizer:\n");
            sb.append(finalizer.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
