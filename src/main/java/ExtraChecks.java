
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
        messages.add(
                "Syntax error at " + at.getLine() + ":"
                        + at.getCharPositionInLine() + " - " + text
        );
    }

    // -----------------------------------------
    // 1. Nullish operator validation
    // -----------------------------------------

    @Override
    public void enterNullishExpression(
            JSParser.NullishExpressionContext ctx) {

        for (JSParser.ExpressionContext side : ctx.expression()) {

            if (side instanceof JSParser.LogicalOrExpressionContext
                    || side instanceof JSParser.LogicalAndExpressionContext) {

                report(
                        ctx.NULLISH().getSymbol(),
                        "'??' cannot be mixed with '||' or '&&' without parentheses - "
                                + "use (a ?? b) || c or a ?? (b || c)"
                );

                return;
            }
        }
    }

    // -----------------------------------------
    // 2. Postfix ++ and --
    // -----------------------------------------

    @Override
    public void enterUpdateExpression(
            JSParser.UpdateExpressionContext ctx) {

        if (!isTarget(ctx.expression())) {

            report(
                    ctx.getStop(),
                    "invalid operand for '" + ctx.getStop().getText()
                            + "': it must be a variable or a property "
                            + "(a, a.b, a[i])"
            );
        }
    }

    // -----------------------------------------
    // 3. Prefix ++ and --
    // -----------------------------------------

    @Override
    public void enterUnaryExpressionNode(
            JSParser.UnaryExpressionNodeContext ctx) {

        int op = ctx.getStart().getType();

        if ((op == JSParser.INCREMENT || op == JSParser.DECREMENT)
                && !isTarget(ctx.expression())) {

            report(
                    ctx.getStart(),
                    "invalid operand for '" + ctx.getStart().getText()
                            + "': it must be a variable or a property "
                            + "(a, a.b, a[i])"
            );
        }
    }

    // -----------------------------------------
    // 4. Assignment validation
    // -----------------------------------------

    @Override
    public void enterAssignmentExpressionNode(
            JSParser.AssignmentExpressionNodeContext ctx) {

        Token op = ((TerminalNode) ctx.getChild(1)).getSymbol();

        if (!isTarget(
                ctx.expression(0),
                op.getType() == JSParser.ASSIGN)) {

            report(
                    op,
                    "invalid assignment target: the left side of '"
                            + op.getText()
                            + "' must be a variable or a property "
                            + "(a, a.b, a[i])"
            );
        }
    }

    // -----------------------------------------
    // 5. Exponentiation validation
    // -----------------------------------------

    @Override
    public void enterPowerExpression(
            JSParser.PowerExpressionContext ctx) {

        if (ctx.expression(0)
                instanceof JSParser.UnaryExpressionNodeContext unary) {

            int op = unary.getStart().getType();

            if (op != JSParser.INCREMENT && op != JSParser.DECREMENT) {

                report(
                        ctx.POWER().getSymbol(),
                        "a unary operator (-, +, !, ~, typeof, ...) "
                                + "cannot come right before '**' - "
                                + "use parentheses: (-a) ** b or -(a ** b)"
                );
            }
        }
    }

    // -----------------------------------------
    // 6. Throw statement validation
    // -----------------------------------------

    @Override
    public void enterThrowStatement(
            JSParser.ThrowStatementContext ctx) {

        noNewLine(
                ctx.THROW().getSymbol(),
                ctx.expressionSequence().getStart(),
                "a new line is not allowed between "
                        + "'throw' and its expression"
        );
    }

    // -----------------------------------------
    // 7. Arrow function validation
    // -----------------------------------------

    @Override
    public void enterArrowFunctionNode(
            JSParser.ArrowFunctionNodeContext ctx) {

        int arrow = 0;

        for (int i = 0; i < ctx.getChildCount(); i++) {

            if (ctx.getChild(i) == ctx.ARROW()) {
                arrow = i;
                break;
            }
        }

        ParseTree before = ctx.getChild(arrow - 1);

        if (before instanceof TerminalNode terminal) {

            noNewLine(
                    terminal.getSymbol(),
                    ctx.ARROW().getSymbol(),
                    "a new line is not allowed before '=>'"
            );
        }

        if (ctx.ASYNC() != null) {

            Token next = ((TerminalNode) ctx.getChild(1)).getSymbol();

            noNewLine(
                    ctx.ASYNC().getSymbol(),
                    next,
                    "a new line is not allowed after 'async'"
            );
        }
    }

    // -----------------------------------------
    // 8. Function declaration validation
    // -----------------------------------------

    @Override
    public void enterFunctionDeclaration(
            JSParser.FunctionDeclarationContext ctx) {

        JSParser.FunctionDeclarationNodeContext functionCtx =
                (JSParser.FunctionDeclarationNodeContext) ctx.functionDecl();

        if (functionCtx.ASYNC() != null) {

            noNewLine(
                    functionCtx.ASYNC().getSymbol(),
                    functionCtx.FUNCTION().getSymbol(),
                    "a new line is not allowed after 'async'"
            );
        }
    }

    // -----------------------------------------
    // 9. Function expression validation
    // -----------------------------------------

    @Override
    public void enterFunctionExpressionNode(
            JSParser.FunctionExpressionNodeContext ctx) {

        if (ctx.ASYNC() != null) {

            noNewLine(
                    ctx.ASYNC().getSymbol(),
                    ctx.FUNCTION().getSymbol(),
                    "a new line is not allowed after 'async'"
            );
        }
    }

    // -----------------------------------------
    // 10. Newline validation
    // -----------------------------------------

    private void noNewLine(
            Token prev,
            Token next,
            String text) {

        if (next.getLine() > prev.getLine()) {
            report(next, text);
        }
    }

    // -----------------------------------------
    // 11. Assignment target validation
    // -----------------------------------------

    private static boolean isTarget(ParseTree tree) {
        return isTarget(tree, false);
    }

    private static boolean isTarget(
            ParseTree tree,
            boolean allowPattern) {

        // a.b or a[b]
        if (tree instanceof JSParser.MemberAccessContext
                || tree instanceof JSParser.IndexAccessContext) {

            return true;
        }

        // Primary expression
        if (tree instanceof JSParser.PrimaryExpressionContext pe) {

            JSParser.PrimaryContext primary = pe.primary();

            // Identifier: a
            if (primary instanceof JSParser.IdentifierPrimaryContext) {
                return true;
            }

            // Array/object destructuring assignment
            if (allowPattern) {

                if (primary instanceof JSParser.ArrayPrimaryContext
                        || primary instanceof JSParser.ObjectPrimaryContext) {

                    return true;
                }
            }

            // Parenthesized expression: (a)
            if (primary instanceof JSParser.ParenthesizedExpressionContext p) {

                JSParser.ExpressionSequenceNodeContext sequence =
                        (JSParser.ExpressionSequenceNodeContext)
                                p.expressionSequence();

                if (sequence.expression().size() == 1) {

                    return isTarget(
                            sequence.expression(0),
                            false
                    );
                }
            }
        }

        return false;
    }
}
