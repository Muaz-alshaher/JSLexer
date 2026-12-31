import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.ArrayList;
import java.util.List;

public class ExtraChecks extends JSParserBaseListener {

    private final List<String> messages = new ArrayList<>();

    public static List<String> run(ParseTree tree) {
        ExtraChecks checks = new ExtraChecks();
        ParseTreeWalker.DEFAULT.walk(checks, tree);
        return checks.messages;
    }

    private void report(Token at, String text) {
        messages.add("Syntax error at " + at.getLine() + ":" + at.getCharPositionInLine() + " - " + text);
    }
    @Override
    public void enterNullish(JSParser.NullishContext ctx) {
        for (JSParser.ExpressionContext side : ctx.expression()) {
            if (side instanceof JSParser.LogicalOrContext || side instanceof JSParser.LogicalAndContext) {
                report(ctx.NULLISH().getSymbol(),
                        "'??' cannot be mixed with '||' or '&&' without parentheses - "
                                + "use (a ?? b) || c  or  a ?? (b || c)");
                return;
            }
        }
    }

    @Override
    public void enterPostfix(JSParser.PostfixContext ctx) {
        if (!isTarget(ctx.expression())) {
            report(ctx.getStop(), "invalid operand for '" + ctx.getStop().getText()
                    + "': it must be a variable or a property (a, a.b, a[i]), not a literal or an expression");
        }
    }

    @Override
    public void enterUnary(JSParser.UnaryContext ctx) {
        int op = ctx.getStart().getType();
        if ((op == JSParser.INCREMENT || op == JSParser.DECREMENT) && !isTarget(ctx.expression())) {
            report(ctx.getStart(), "invalid operand for '" + ctx.getStart().getText()
                    + "': it must be a variable or a property (a, a.b, a[i]), not a literal or an expression");
        }
    }

    @Override
    public void enterAssignment(JSParser.AssignmentContext ctx) {
        Token op = ((TerminalNode) ctx.getChild(1)).getSymbol();
        if (!isTarget(ctx.expression(0), op.getType() == JSParser.ASSIGN)) {
            report(op, "invalid assignment target: the left side of '" + op.getText()
                    + "' must be a variable or a property (a, a.b, a[i]), not a literal or an expression");
        }
    }

    @Override
    public void enterPower(JSParser.PowerContext ctx) {
        if (ctx.expression(0) instanceof JSParser.UnaryContext u) {
            int op = u.getStart().getType();
            if (op != JSParser.INCREMENT && op != JSParser.DECREMENT) {
                report(ctx.POWER().getSymbol(),
                        "a unary operator (-, +, !, ~, typeof, ...) cannot come right before '**' - "
                                + "use parentheses: (-a) ** b  or  -(a ** b)");
            }
        }
    }

    @Override
    public void enterThrowStatement(JSParser.ThrowStatementContext ctx) {
        noNewLine(
                ctx.THROW().getSymbol(),
                ctx.expressionSequence().getStart(),
                "a new line is not allowed between 'throw' and its expression"
        );
    }
    @Override
    public void enterArrowFunction(JSParser.ArrowFunctionContext ctx) {
        int arrow = 0;
        for (int i = 0; i < ctx.getChildCount(); i++) {
            if (ctx.getChild(i) == ctx.ARROW()) { arrow = i; break; }
        }
        ParseTree before = ctx.getChild(arrow - 1);                       // ")" or the parameter name
        if (before instanceof TerminalNode t) {
            noNewLine(t.getSymbol(), ctx.ARROW().getSymbol(), "a new line is not allowed before '=>'");
        }
        if (ctx.ASYNC() != null) {
            Token next = ((TerminalNode) ctx.getChild(1)).getSymbol();    // "(" or the parameter name
            noNewLine(ctx.ASYNC().getSymbol(), next, "a new line is not allowed after 'async'");
        }
    }

    @Override
    public void enterFunctionDeclaration(JSParser.FunctionDeclarationContext ctx) {
        JSParser.FunctionDeclContext functionCtx = ctx.functionDecl();

        if (functionCtx.ASYNC() != null) {
            noNewLine(
                    functionCtx.ASYNC().getSymbol(),
                    functionCtx.FUNCTION().getSymbol(),
                    "a new line is not allowed after 'async'"
            );
        }
    }

    @Override
    public void enterFunctionExpression(JSParser.FunctionExpressionContext ctx) {
        if (ctx.ASYNC() != null)
            noNewLine(ctx.ASYNC().getSymbol(), ctx.FUNCTION().getSymbol(), "a new line is not allowed after 'async'");
    }

    private void noNewLine(Token prev, Token next, String text) {
        if (next.getLine() > prev.getLine()) report(next, text);
    }

    private static boolean isTarget(ParseTree e) {
        return isTarget(e, false);
    }

    private static boolean isTarget(ParseTree e, boolean allowPattern) {
        if (e instanceof JSParser.MemberAccessContext || e instanceof JSParser.IndexAccessContext) return true;
        if (e instanceof JSParser.PrimaryExprContext pe) {
            JSParser.PrimaryContext p = pe.primary();
            if (p.IDENTIFIER() != null) return true;                      // "this" alone is not a target
            if (p.arrayLiteral() != null || p.objectLiteral() != null) return allowPattern;
            if (p.expressionSequence() != null && p.expressionSequence().expression().size() == 1)
                return isTarget(p.expressionSequence().expression(0), false);
        }
        return false;
    }
}
