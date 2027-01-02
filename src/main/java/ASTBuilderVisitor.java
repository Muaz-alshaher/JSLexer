import org.antlr.v4.runtime.ParserRuleContext;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import ast.*;

public class ASTBuilderVisitor extends JSParserBaseVisitor<ASTNode> {

    // =====================================================
    // 1. Program
    // =====================================================

    @Override
    public ASTNode visitProgram(JSParser.ProgramContext ctx) {

        List<ASTNode> statements = new ArrayList<>();

        for (JSParser.StatementContext statementCtx : ctx.statement()) {
            ASTNode statement = visit(statementCtx);

            if (statement != null) {
                statements.add(statement);
            }
        }

        return new Program(statements);
    }

    // =====================================================
    // 2. Statements
    // =====================================================

    @Override
    public ASTNode visitBlockStatement(JSParser.BlockStatementContext ctx) {
        return visit(ctx.block());
    }

    @Override
    public ASTNode visitBlockStatementNode(
            JSParser.BlockStatementNodeContext ctx
    ) {

        List<ASTNode> statements = new ArrayList<>();

        for (JSParser.StatementContext statementCtx : ctx.statement()) {
            ASTNode statement = visit(statementCtx);

            if (statement != null) {
                statements.add(statement);
            }
        }

        return new BlockStatement(statements);
    }

    @Override
    public ASTNode visitExpressionStatement(
            JSParser.ExpressionStatementContext ctx
    ) {
        ASTNode expression = visit(ctx.expressionSequence());

        return new ExpressionStatement(expression);
    }

    @Override
    public ASTNode visitEmptyStatement(JSParser.EmptyStatementContext ctx) {
        return new EmptyStatement();
    }

    // =====================================================
    // 3. If Statement
    // =====================================================

    @Override
    public ASTNode visitIfStatement(JSParser.IfStatementContext ctx) {
        return visit(ctx.ifStmt());
    }

    @Override
    public ASTNode visitIfStatementNode(
            JSParser.IfStatementNodeContext ctx
    ) {

        ASTNode test = visit(ctx.expressionSequence());

        ASTNode consequent = visit(ctx.statement(0));

        ASTNode alternate = null;

        if (ctx.statement().size() > 1) {
            alternate = visit(ctx.statement(1));
        }

        return new IfStatement(test, consequent, alternate);
    }

    // =====================================================
    // 4. Variable Declarations
    // =====================================================

    @Override
    public ASTNode visitVariableDeclaration(
            JSParser.VariableDeclarationContext ctx
    ) {
        return visit(ctx.variableDecl());
    }

    @Override
    public ASTNode visitVariableDeclarationNormal(
            JSParser.VariableDeclarationNormalContext ctx
    ) {

        List<ASTNode> declarations = new ArrayList<>();

        for (JSParser.DeclaratorContext declaratorCtx : ctx.declarator()) {
            ASTNode declaration = visit(declaratorCtx);

            if (declaration != null) {
                declarations.add(declaration);
            }
        }

        String kind;

        if (ctx.VAR() != null) {
            kind = "var";
        } else {
            kind = "let";
        }

        return new VariableDeclaration(kind, declarations);
    }

    @Override
    public ASTNode visitVariableDeclarationConst(
            JSParser.VariableDeclarationConstContext ctx
    ) {

        List<ASTNode> declarations = new ArrayList<>();

        for (JSParser.ConstDeclaratorContext declaratorCtx
                : ctx.constDeclarator()) {

            ASTNode declaration = visit(declaratorCtx);

            if (declaration != null) {
                declarations.add(declaration);
            }
        }

        return new VariableDeclaration("const", declarations);
    }

    // =====================================================
    // 5. Variable Declarators
    // =====================================================

    @Override
    public ASTNode visitVariableDeclarator(
            JSParser.VariableDeclaratorContext ctx
    ) {

        Identifier id = new Identifier(ctx.IDENTIFIER().getText());

        ASTNode initializer = null;

        if (ctx.expression() != null) {
            initializer = visit(ctx.expression());
        }

        return new ast.VariableDeclarator(id, initializer);
    }

    @Override
    public ASTNode visitConstDeclaratorNode(
            JSParser.ConstDeclaratorNodeContext ctx
    ) {

        ASTNode id;

        if (ctx.IDENTIFIER() != null) {
            id = new Identifier(ctx.IDENTIFIER().getText());
        } else {
            id = visit(ctx.pattern());
        }

        ASTNode initializer = visit(ctx.expression());

        return new ast.VariableDeclarator(id, initializer);
    }

    // =====================================================
    // 6. Jump Statements
    // =====================================================

    @Override
    public ASTNode visitJumpStmt(JSParser.JumpStmtContext ctx) {
        return visit(ctx.jumpStatement());
    }

    @Override
    public ASTNode visitReturnStatement(
            JSParser.ReturnStatementContext ctx
    ) {

        ASTNode argument = null;

        if (ctx.expressionSequence() != null) {
            argument = visit(ctx.expressionSequence());
        }

        return new ReturnStatement(argument);
    }

    @Override
    public ASTNode visitBreakStatement(
            JSParser.BreakStatementContext ctx
    ) {

        Identifier label = null;

        if (ctx.IDENTIFIER() != null) {
            label = new Identifier(ctx.IDENTIFIER().getText());
        }

        return new BreakStatement(label);
    }

    @Override
    public ASTNode visitContinueStatement(
            JSParser.ContinueStatementContext ctx
    ) {

        Identifier label = null;

        if (ctx.IDENTIFIER() != null) {
            label = new Identifier(ctx.IDENTIFIER().getText());
        }

        return new ContinueStatement(label);
    }

    @Override
    public ASTNode visitThrowStatement(
            JSParser.ThrowStatementContext ctx
    ) {

        ASTNode argument = visit(ctx.expressionSequence());

        return new ThrowStatement(argument);
    }

    // =====================================================
    // 7. Labeled Statement
    // =====================================================

    @Override
    public ASTNode visitLabeledStatement(
            JSParser.LabeledStatementContext ctx
    ) {
        return visit(ctx.labelledStmt());
    }

    @Override
    public ASTNode visitLabeledStatementNode(
            JSParser.LabeledStatementNodeContext ctx
    ) {

        Identifier label = new Identifier(ctx.IDENTIFIER().getText());

        ASTNode body = visit(ctx.statement());

        return new LabeledStatement(label, body);
    }

    // ======================================================
// Expressions - Helpers
// ======================================================

    private ASTNode visitNode(
            org.antlr.v4.runtime.tree.ParseTree tree
    ) {
        return tree == null ? null : visit(tree);
    }

    private String operator(
            org.antlr.v4.runtime.Token token
    ) {
        return token == null ? null : token.getText();
    }

    private ASTNode buildSequence(
            List<JSParser.ExpressionContext> expressions
    ) {
        List<ASTNode> nodes = new ArrayList<>();

        for (JSParser.ExpressionContext expression : expressions) {
            nodes.add(visit(expression));
        }

        if (nodes.size() == 1) {
            return nodes.get(0);
        }

        return new SequenceExpression(nodes);
    }
    private List<ASTNode> buildArguments(
            JSParser.ArgumentsContext ctx
    ) {
        List<ASTNode> arguments = new ArrayList<>();

        if (ctx == null) {
            return arguments;
        }

        JSParser.ArgumentsListContext argumentsCtx =
                (JSParser.ArgumentsListContext) ctx;

        for (JSParser.ArgumentContext argument : argumentsCtx.argument()) {
            arguments.add(visit(argument));
        }

        return arguments;
    }


// ======================================================
// Expression Sequence
// ======================================================

    @Override
    public ASTNode visitExpressionSequenceNode(
            JSParser.ExpressionSequenceNodeContext ctx
    ) {
        List<ASTNode> expressions = new ArrayList<>();

        for (JSParser.ExpressionContext expression : ctx.expression()) {
            expressions.add(visit(expression));
        }

        if (expressions.size() == 1) {
            return expressions.get(0);
        }

        return new SequenceExpression(expressions);
    }


// ======================================================
// Expression wrappers
// ======================================================

    @Override
    public ASTNode visitPrimaryExpression(
            JSParser.PrimaryExpressionContext ctx
    ) {
        return visit(ctx.primary());
    }

    @Override
    public ASTNode visitArrowExpression(
            JSParser.ArrowExpressionContext ctx
    ) {
        return visit(ctx.arrowFunction());
    }

    @Override
    public ASTNode visitFunctionExpressionAlternative(
            JSParser.FunctionExpressionAlternativeContext ctx
    ) {
        return visit(ctx.functionExpression());
    }

    @Override
    public ASTNode visitClassExpressionAlternative(
            JSParser.ClassExpressionAlternativeContext ctx
    ) {
        return visit(ctx.classExpression());
    }


// ======================================================
// Primary Expressions
// ======================================================

    @Override
    public ASTNode visitIdentifierPrimary(
            JSParser.IdentifierPrimaryContext ctx
    ) {
        return new Identifier(ctx.IDENTIFIER().getText());
    }

    @Override
    public ASTNode visitThisPrimary(
            JSParser.ThisPrimaryContext ctx
    ) {
        return new ThisExpression();
    }

    @Override
    public ASTNode visitSuperPrimary(
            JSParser.SuperPrimaryContext ctx
    ) {
        return new Super();
    }

    @Override
    public ASTNode visitLiteralPrimary(
            JSParser.LiteralPrimaryContext ctx
    ) {
        return visit(ctx.literal());
    }

    @Override
    public ASTNode visitParenthesizedExpression(
            JSParser.ParenthesizedExpressionContext ctx
    ) {
        return visit(ctx.expressionSequence());
    }


// ======================================================
// Literal
// ======================================================

    @Override
    public ASTNode visitLiteralValue(
            JSParser.LiteralValueContext ctx
    ) {
        String raw = ctx.getText();

        if (ctx.INTEGER() != null) {
            return new Literal(raw, "Integer");
        }

        if (ctx.FLOAT() != null) {
            return new Literal(raw, "Float");
        }

        if (ctx.HEX_NUMBER() != null) {
            return new Literal(raw, "HexNumber");
        }

        if (ctx.OCTAL_NUMBER() != null) {
            return new Literal(raw, "OctalNumber");
        }

        if (ctx.BINARY_NUMBER() != null) {
            return new Literal(raw, "BinaryNumber");
        }

        if (ctx.BIGINT() != null) {
            return new Literal(raw, "BigInt");
        }

        if (ctx.STRING() != null) {
            return new Literal(raw, "String");
        }

        if (ctx.BOOLEAN() != null) {
            return new Literal(raw, "Boolean");
        }

        if (ctx.NULL() != null) {
            return new Literal(null, "Null");
        }

        if (ctx.REGEX() != null) {
            return new Literal(raw, "RegExp");
        }

        if (ctx.templateLiteral() != null) {
            return visit(ctx.templateLiteral());
        }

        throw new IllegalStateException(
                "Unsupported literal: " + raw
        );
    }


// ======================================================
// Member Expressions
// ======================================================

    @Override
    public ASTNode visitMemberAccess(
            JSParser.MemberAccessContext ctx
    ) {
        ASTNode object = visit(ctx.expression());
        ASTNode property = new Identifier(
                ctx.propertyName().getText()
        );

        return new MemberExpression(
                object,
                property,
                false,
                false
        );
    }

    @Override
    public ASTNode visitIndexAccess(
            JSParser.IndexAccessContext ctx
    ) {
        ASTNode object = visit(ctx.expression(0));
        ASTNode property = visit(ctx.expression(1));

        return new MemberExpression(
                object,
                property,
                true,
                false
        );
    }

    @Override
    public ASTNode visitOptionalMember(
            JSParser.OptionalMemberContext ctx
    ) {
        ASTNode object = visit(ctx.expression());

        ASTNode property = new Identifier(
                ctx.propertyName().getText()
        );

        return new MemberExpression(
                object,
                property,
                false,
                true
        );
    }

    @Override
    public ASTNode visitOptionalIndex(
            JSParser.OptionalIndexContext ctx
    ) {
        ASTNode object = visit(ctx.expression(0));
        ASTNode property = visit(ctx.expression(1));

        return new MemberExpression(
                object,
                property,
                true,
                true
        );
    }


// ======================================================
// Call Expressions
// ======================================================

    @Override
    public ASTNode visitCallExpression(
            JSParser.CallExpressionContext ctx
    ) {
        ASTNode callee = visit(ctx.expression());

        List<ASTNode> arguments = buildArguments(ctx.arguments());

        return new CallExpression(
                callee,
                arguments,
                false
        );
    }

    @Override
    public ASTNode visitOptionalCall(
            JSParser.OptionalCallContext ctx
    ) {
        ASTNode callee = visit(ctx.expression());

        List<ASTNode> arguments = buildArguments(ctx.arguments());

        return new CallExpression(
                callee,
                arguments,
                true
        );
    }

    @Override
    public ASTNode visitArgumentsList(
            JSParser.ArgumentsListContext ctx
    ) {
        List<ASTNode> arguments = new ArrayList<>();

        for (JSParser.ArgumentContext argument : ctx.argument()) {
            arguments.add(visit(argument));
        }

        return new SequenceExpression(arguments);
    }

    @Override
    public ASTNode visitArgumentNode(
            JSParser.ArgumentNodeContext ctx
    ) {
        ASTNode argument = visit(ctx.expression());

        if (ctx.ELLIPSIS() != null) {
            return new SpreadElement(argument);
        }

        return argument;
    }


// ======================================================
// New Expression
// ======================================================

    @Override
    public ASTNode visitNewExpression(
            JSParser.NewExpressionContext ctx
    ) {
        ASTNode callee = visit(ctx.newTarget());

        List<ASTNode> arguments = buildArguments(ctx.arguments());

        return new NewExpression(callee, arguments);
    }

    @Override
    public ASTNode visitNewTargetPath(
            JSParser.NewTargetPathContext ctx
    ) {
        ASTNode current = visit(ctx.primary());

        /*
         * NewTargetPath supports repeated .property and [expression]
         * segments. We will handle the complete mixed sequence after
         * adding explicit labels to these grammar segments.
         *
         * This base case supports: new Foo()
         */
        if (ctx.propertyName().isEmpty() &&
                ctx.expression().isEmpty()) {
            return current;
        }

        throw new UnsupportedOperationException(
                "Complex new target paths are not supported yet: "
                        + ctx.getText()
        );
    }

    @Override
    public ASTNode visitNestedNewTarget(
            JSParser.NestedNewTargetContext ctx
    ) {
        ASTNode callee = visit(ctx.newTarget());

        List<ASTNode> arguments = buildArguments(ctx.arguments());

        return new NewExpression(callee, arguments);
    }


// ======================================================
// Binary Expressions
// ======================================================

    @Override
    public ASTNode visitPowerExpression(
            JSParser.PowerExpressionContext ctx
    ) {
        return new BinaryExpression(
                "**",
                visit(ctx.expression(0)),
                visit(ctx.expression(1))
        );
    }

    @Override
    public ASTNode visitMultiplicativeExpression(
            JSParser.MultiplicativeExpressionContext ctx
    ) {
        String op;

        if (ctx.MULTIPLY() != null) {
            op = "*";
        } else if (ctx.DIVIDE() != null) {
            op = "/";
        } else {
            op = "%";
        }

        return new BinaryExpression(
                op,
                visit(ctx.expression(0)),
                visit(ctx.expression(1))
        );
    }

    @Override
    public ASTNode visitAdditiveExpression(
            JSParser.AdditiveExpressionContext ctx
    ) {
        String op = ctx.PLUS() != null ? "+" : "-";

        return new BinaryExpression(
                op,
                visit(ctx.expression(0)),
                visit(ctx.expression(1))
        );
    }

    @Override
    public ASTNode visitShiftExpression(
            JSParser.ShiftExpressionContext ctx
    ) {
        String op;

        if (ctx.LSHIFT() != null) {
            op = "<<";
        } else if (ctx.RSHIFT() != null) {
            op = ">>";
        } else {
            op = ">>>";
        }

        return new BinaryExpression(
                op,
                visit(ctx.expression(0)),
                visit(ctx.expression(1))
        );
    }

    @Override
    public ASTNode visitRelationalExpression(
            JSParser.RelationalExpressionContext ctx
    ) {
        String op;

        if (ctx.LESS() != null) {
            op = "<";
        } else if (ctx.GREATER() != null) {
            op = ">";
        } else if (ctx.LESS_EQUAL() != null) {
            op = "<=";
        } else if (ctx.GREATER_EQUAL() != null) {
            op = ">=";
        } else if (ctx.INSTANCEOF() != null) {
            op = "instanceof";
        } else {
            op = "in";
        }

        return new BinaryExpression(
                op,
                visit(ctx.expression(0)),
                visit(ctx.expression(1))
        );
    }

    @Override
    public ASTNode visitEqualityExpression(
            JSParser.EqualityExpressionContext ctx
    ) {
        String op;

        if (ctx.EQUAL() != null) {
            op = "==";
        } else if (ctx.NOT_EQUAL() != null) {
            op = "!=";
        } else if (ctx.STRICT_EQUAL() != null) {
            op = "===";
        } else {
            op = "!==";
        }

        return new BinaryExpression(
                op,
                visit(ctx.expression(0)),
                visit(ctx.expression(1))
        );
    }

    @Override
    public ASTNode visitBitwiseAndExpression(
            JSParser.BitwiseAndExpressionContext ctx
    ) {
        return new BinaryExpression(
                "&",
                visit(ctx.expression(0)),
                visit(ctx.expression(1))
        );
    }

    @Override
    public ASTNode visitBitwiseXorExpression(
            JSParser.BitwiseXorExpressionContext ctx
    ) {
        return new BinaryExpression(
                "^",
                visit(ctx.expression(0)),
                visit(ctx.expression(1))
        );
    }

    @Override
    public ASTNode visitBitwiseOrExpression(
            JSParser.BitwiseOrExpressionContext ctx
    ) {
        return new BinaryExpression(
                "|",
                visit(ctx.expression(0)),
                visit(ctx.expression(1))
        );
    }


// ======================================================
// Logical Expressions
// ======================================================

    @Override
    public ASTNode visitLogicalAndExpression(
            JSParser.LogicalAndExpressionContext ctx
    ) {
        return new LogicalExpression(
                "&&",
                visit(ctx.expression(0)),
                visit(ctx.expression(1))
        );
    }

    @Override
    public ASTNode visitLogicalOrExpression(
            JSParser.LogicalOrExpressionContext ctx
    ) {
        return new LogicalExpression(
                "||",
                visit(ctx.expression(0)),
                visit(ctx.expression(1))
        );
    }

    @Override
    public ASTNode visitNullishExpression(
            JSParser.NullishExpressionContext ctx
    ) {
        return new LogicalExpression(
                "??",
                visit(ctx.expression(0)),
                visit(ctx.expression(1))
        );
    }


// ======================================================
// Unary / Update Expressions
// ======================================================

    @Override
    public ASTNode visitUnaryExpressionNode(
            JSParser.UnaryExpressionNodeContext ctx
    ) {
        ASTNode argument = visit(ctx.expression());

        if (ctx.INCREMENT() != null) {
            return new UpdateExpression("++", argument, true);
        }

        if (ctx.DECREMENT() != null) {
            return new UpdateExpression("--", argument, true);
        }

        if (ctx.AWAIT() != null) {
            return new AwaitExpression(argument);
        }

        return new UnaryExpression(
                ctx.getStart().getText(),
                argument
        );
    }

    @Override
    public ASTNode visitUpdateExpression(
            JSParser.UpdateExpressionContext ctx
    ) {
        String op = ctx.INCREMENT() != null ? "++" : "--";

        return new UpdateExpression(
                op,
                visit(ctx.expression()),
                false
        );
    }


// ======================================================
// Assignment / Conditional Expressions
// ======================================================

    @Override
    public ASTNode visitAssignmentExpressionNode(
            JSParser.AssignmentExpressionNodeContext ctx
    ) {
        JSParser.ExpressionContext leftCtx = ctx.expression(0);
        JSParser.ExpressionContext rightCtx = ctx.expression(1);

        String fullText = ctx.getText();
        String leftText = leftCtx.getText();
        String rightText = rightCtx.getText();

        String operator = fullText.substring(
                leftText.length(),
                fullText.length() - rightText.length()
        );

        return new AssignmentExpression(
                operator,
                visit(leftCtx),
                visit(rightCtx)
        );
    }

    @Override
    public ASTNode visitConditionalExpression(
            JSParser.ConditionalExpressionContext ctx
    ) {
        return new ConditionalExpression(
                visit(ctx.expression(0)),
                visit(ctx.expression(1)),
                visit(ctx.ternaryElse())
        );
    }

    @Override
    public ASTNode visitTernaryElseExpression(
            JSParser.TernaryElseExpressionContext ctx
    ) {
        return visit(ctx.expression());
    }


// ======================================================
// Yield Expression
// ======================================================

    @Override
    public ASTNode visitYieldExpression(
            JSParser.YieldExpressionContext ctx
    ) {
        ASTNode argument = null;

        if (ctx.expression() != null) {
            argument = visit(ctx.expression());
        }

        return new YieldExpression(
                argument,
                ctx.MULTIPLY() != null
        );
    }


    // ======================================================
// Functions - Helpers
// ======================================================

    private List<ASTNode> buildParameters(
            JSParser.ParametersContext ctx
    ) {
        List<ASTNode> params = new ArrayList<>();

        if (ctx == null) {
            return params;
        }

        if (ctx instanceof JSParser.ParameterListContext parameterList) {

            for (JSParser.ParameterContext parameter
                    : parameterList.parameter()) {

                params.add(visit(parameter));
            }

            if (parameterList.restParameter() != null) {
                params.add(visit(parameterList.restParameter()));
            }

        } else if (ctx instanceof JSParser.RestParameterListContext restList) {

            params.add(visit(restList.restParameter()));
        }

        return params;
    }

    private BlockStatement buildFunctionBody(
            JSParser.BlockContext ctx
    ) {
        ASTNode body = visit(ctx);

        if (!(body instanceof BlockStatement)) {
            throw new IllegalStateException(
                    "Function body must be a BlockStatement"
            );
        }

        return (BlockStatement) body;
    }

    // ======================================================
// Function Declaration
// ======================================================

    @Override
    public ASTNode visitFunctionDeclaration(
            JSParser.FunctionDeclarationContext ctx
    ) {
        return visit(ctx.functionDecl());
    }

    @Override
    public ASTNode visitFunctionDeclarationNode(
            JSParser.FunctionDeclarationNodeContext ctx
    ) {

        Identifier id = new Identifier(
                ctx.IDENTIFIER().getText()
        );

        List<ASTNode> params = buildParameters(
                ctx.parameters()
        );

        BlockStatement body = buildFunctionBody(
                ctx.block()
        );

        boolean isAsync = ctx.ASYNC() != null;
        boolean generator = ctx.MULTIPLY() != null;

        return new FunctionDeclaration(
                id,
                params,
                body,
                isAsync,
                generator
        );
    }

    // ======================================================
// Function Expression
// ======================================================

    @Override
    public ASTNode visitFunctionExpressionNode(
            JSParser.FunctionExpressionNodeContext ctx
    ) {

        Identifier id = null;

        if (ctx.IDENTIFIER() != null) {
            id = new Identifier(
                    ctx.IDENTIFIER().getText()
            );
        }

        List<ASTNode> params = buildParameters(
                ctx.parameters()
        );

        BlockStatement body = buildFunctionBody(
                ctx.block()
        );

        boolean isAsync = ctx.ASYNC() != null;
        boolean generator = ctx.MULTIPLY() != null;

        return new FunctionExpression(
                id,
                params,
                body,
                isAsync,
                generator
        );
    }
    // ======================================================
// Arrow Function
// ======================================================

    @Override
    public ASTNode visitArrowFunctionNode(
            JSParser.ArrowFunctionNodeContext ctx
    ) {

        List<ASTNode> params = new ArrayList<>();

        // Single parameter: x => x * 2
        if (ctx.IDENTIFIER() != null) {

            params.add(
                    new Identifier(ctx.IDENTIFIER().getText())
            );

        } else {

            params = buildParameters(ctx.parameters());
        }

        ASTNode body;

        if (ctx.block() != null) {
            body = visit(ctx.block());
        } else {
            body = visit(ctx.expression());
        }

        boolean isAsync = ctx.ASYNC() != null;

        return new ArrowFunctionExpression(
                params,
                body,
                isAsync
        );
    }
    // ======================================================
// Parameters
// ======================================================

    @Override
    public ASTNode visitParameterNode(
            JSParser.ParameterNodeContext ctx
    ) {

        ASTNode parameter;

        if (ctx.IDENTIFIER() != null) {

            parameter = new Identifier(
                    ctx.IDENTIFIER().getText()
            );

        } else {

            parameter = visit(ctx.pattern());
        }

        if (ctx.expression() != null) {

            ASTNode defaultValue = visit(ctx.expression());

            return new AssignmentPattern(
                    parameter,
                    defaultValue
            );
        }

        return parameter;
    }

    @Override
    public ASTNode visitRestParameterEntry(
            JSParser.RestParameterEntryContext ctx
    ) {

        Identifier argument = new Identifier(
                ctx.IDENTIFIER().getText()
        );

        return new RestElement(argument);
    }

    // ======================================================
// Class Declaration
// ======================================================

    @Override
    public ASTNode visitClassDeclaration(
            JSParser.ClassDeclarationContext ctx
    ) {
        return visit(ctx.classDecl());
    }

    @Override
    public ASTNode visitClassDeclarationNode(
            JSParser.ClassDeclarationNodeContext ctx
    ) {

        Identifier id = new Identifier(
                ctx.IDENTIFIER().getText()
        );

        ASTNode superClass = null;

        if (ctx.expression() != null) {
            superClass = visit(ctx.expression());
        }

        ClassBody body = (ClassBody) visit(ctx.classBody());

        return new ClassDeclaration(
                id,
                superClass,
                body
        );
    }
    // ======================================================
// Class Expression
// ======================================================

    @Override
    public ASTNode visitClassExpressionNode(
            JSParser.ClassExpressionNodeContext ctx
    ) {

        Identifier id = null;

        if (ctx.IDENTIFIER() != null) {
            id = new Identifier(
                    ctx.IDENTIFIER().getText()
            );
        }

        ASTNode superClass = null;

        if (ctx.expression() != null) {
            superClass = visit(ctx.expression());
        }

        ClassBody body = (ClassBody) visit(ctx.classBody());

        return new ClassExpression(
                id,
                superClass,
                body
        );
    }
    // ======================================================
// Class Body
// ======================================================

    @Override
    public ASTNode visitClassBodyNode(
            JSParser.ClassBodyNodeContext ctx
    ) {

        List<ASTNode> members = new ArrayList<>();

        for (JSParser.ClassMemberContext member : ctx.classMember()) {

            ASTNode node = visit(member);

            if (node != null) {
                members.add(node);
            }
        }

        return new ClassBody(members);
    }
    // ======================================================
// Class Method Helper
// ======================================================

    private FunctionExpression buildClassFunction(
            JSParser.ParametersContext parametersCtx,
            JSParser.BlockContext bodyCtx,
            boolean isAsync,
            boolean generator
    ) {

        List<ASTNode> params = buildParameters(parametersCtx);

        BlockStatement body = buildFunctionBody(bodyCtx);

        return new FunctionExpression(
                null,
                params,
                body,
                isAsync,
                generator
        );
    }
    @Override
    public ASTNode visitClassMethod(
            JSParser.ClassMethodContext ctx
    ) {

        ASTNode key = visit(ctx.classKey());

        FunctionExpression function = buildClassFunction(
                ctx.parameters(),
                ctx.block(),
                ctx.ASYNC() != null,
                ctx.MULTIPLY() != null
        );

        boolean isStatic = ctx.STATIC() != null;

        boolean computed = isComputedClassKey(ctx.classKey());

        return new MethodDefinition(
                key,
                function,
                "method",
                computed,
                isStatic
        );
    }
    @Override
    public ASTNode visitClassAccessor(
            JSParser.ClassAccessorContext ctx
    ) {

        ASTNode key = visit(ctx.classKey());

        FunctionExpression function = buildClassFunction(
                ctx.parameters(),
                ctx.block(),
                false,
                false
        );

        String kind = ctx.accessor().getText();

        boolean isStatic = ctx.STATIC() != null;

        boolean computed = isComputedClassKey(ctx.classKey());

        return new MethodDefinition(
                key,
                function,
                kind,
                computed,
                isStatic
        );
    }
    // ======================================================
// Class Field
// ======================================================

    @Override
    public ASTNode visitClassField(
            JSParser.ClassFieldContext ctx
    ) {

        ASTNode key = visit(ctx.classKey());

        ASTNode value = null;

        if (ctx.expression() != null) {
            value = visit(ctx.expression());
        }

        boolean computed = isComputedClassKey(ctx.classKey());

        boolean isStatic = ctx.STATIC() != null;

        return new PropertyDefinition(
                key,
                value,
                computed,
                isStatic
        );
    }
    @Override
    public ASTNode visitStaticBlock(
            JSParser.StaticBlockContext ctx
    ) {
        BlockStatement block = buildFunctionBody(ctx.block());

        return new StaticBlock(block.getStatements());
    }
    @Override
    public ASTNode visitClassEmpty(
            JSParser.ClassEmptyContext ctx
    ) {
        return null;
    }
    // ======================================================
// Class Keys
// ======================================================

    @Override
    public ASTNode visitClassPropertyKey(
            JSParser.ClassPropertyKeyContext ctx
    ) {
        return visit(ctx.propertyKey());
    }

    @Override
    public ASTNode visitPrivateClassPropertyKey(
            JSParser.PrivateClassPropertyKeyContext ctx
    ) {

        return new Identifier(
                ctx.PRIVATE_IDENTIFIER().getText()
        );
    }
    @Override
    public ASTNode visitNamedPropertyKey(
            JSParser.NamedPropertyKeyContext ctx
    ) {

        return new Identifier(
                ctx.propertyName().getText()
        );
    }

    @Override
    public ASTNode visitStringPropertyKey(
            JSParser.StringPropertyKeyContext ctx
    ) {

        return new Literal(
                ctx.STRING().getText(),
                "String"
        );
    }

    @Override
    public ASTNode visitIntegerPropertyKey(
            JSParser.IntegerPropertyKeyContext ctx
    ) {

        return new Literal(
                ctx.INTEGER().getText(),
                "Integer"
        );
    }

    @Override
    public ASTNode visitFloatPropertyKey(
            JSParser.FloatPropertyKeyContext ctx
    ) {

        return new Literal(
                ctx.FLOAT().getText(),
                "Float"
        );
    }

    @Override
    public ASTNode visitComputedPropertyKey(
            JSParser.ComputedPropertyKeyContext ctx
    ) {

        return visit(ctx.expression());
    }
    private boolean isComputedClassKey(
            JSParser.ClassKeyContext ctx
    ) {

        if (ctx instanceof JSParser.ClassPropertyKeyContext propertyKeyCtx) {

            return propertyKeyCtx.propertyKey()
                    instanceof JSParser.ComputedPropertyKeyContext;
        }

        return false;
    }


    @Override
    public ASTNode visitLoopStatement(
            JSParser.LoopStatementContext ctx
    ) {
        return visit(ctx.loopStmt());
    }
    @Override
    public ASTNode visitWhileStatement(
            JSParser.WhileStatementContext ctx
    ) {
        ASTNode test = visit(ctx.expressionSequence());
        ASTNode body = visit(ctx.statement());

        return new WhileStatement(test, body);
    }
    @Override
    public ASTNode visitDoWhileStatement(
            JSParser.DoWhileStatementContext ctx
    ) {
        ASTNode body = visit(ctx.statement());
        ASTNode test = visit(ctx.expressionSequence());

        return new DoWhileStatement(body, test);
    }
    @Override
    public ASTNode visitForStatement(
            JSParser.ForStatementContext ctx
    ) {
        ASTNode init = null;
        ASTNode test = null;
        ASTNode update = null;

        if (ctx.forInit() != null) {
            init = visit(ctx.forInit());
        }

        List<JSParser.ExpressionSequenceContext> expressions =
                ctx.expressionSequence();

        if (!expressions.isEmpty()) {
            test = visit(expressions.get(0));
        }

        if (expressions.size() > 1) {
            update = visit(expressions.get(1));
        }

        ASTNode body = visit(ctx.statement());

        return new ForStatement(init, test, update, body);
    }
    @Override
    public ASTNode visitVariableForInit(
            JSParser.VariableForInitContext ctx
    ) {
        return visit(ctx.variableDecl());
    }

    @Override
    public ASTNode visitExpressionForInit(
            JSParser.ExpressionForInitContext ctx
    ) {
        return visit(ctx.expressionSequence());
    }

    @Override
    public ASTNode visitForInStatement(
            JSParser.ForInStatementContext ctx
    ) {
        ASTNode left = visit(ctx.forTarget());
        ASTNode right = visit(ctx.expression());
        ASTNode body = visit(ctx.statement());

        return new ForInStatement(left, right, body);
    }
    @Override
    public ASTNode visitForOfStatement(
            JSParser.ForOfStatementContext ctx
    ) {
        ASTNode left = visit(ctx.forTarget());
        ASTNode right = visit(ctx.expression());
        ASTNode body = visit(ctx.statement());

        boolean isAwait = ctx.AWAIT() != null;

        return new ForOfStatement(
                left,
                right,
                body,
                isAwait
        );
    }
    @Override
    public ASTNode visitIdentifierForTarget(
            JSParser.IdentifierForTargetContext ctx
    ) {
        return new Identifier(ctx.IDENTIFIER().getText());
    }
    @Override
    public ASTNode visitDeclarationForTarget(
            JSParser.DeclarationForTargetContext ctx
    ) {
        String kind;

        if (ctx.VAR() != null) {
            kind = "var";
        } else if (ctx.LET() != null) {
            kind = "let";
        } else {
            kind = "const";
        }

        ASTNode id;

        if (ctx.IDENTIFIER() != null) {
            id = new Identifier(ctx.IDENTIFIER().getText());
        } else {
            id = visit(ctx.pattern());
        }

        VariableDeclarator declarator =
                new VariableDeclarator(id, null);

        List<ASTNode> declarations = new ArrayList<>();
        declarations.add(declarator);

        return new VariableDeclaration(kind, declarations);
    }
    @Override
    public ASTNode visitSwitchStatement(JSParser.SwitchStatementContext ctx) {
        return visit(ctx.switchStmt());
    }
    @Override
    public ASTNode visitSwitchStatementNode(JSParser.SwitchStatementNodeContext ctx) {

        ASTNode discriminant = visit(ctx.expressionSequence());

        List<ParserRuleContext> clauses = new ArrayList<>();

        // Add all case clauses.
        clauses.addAll(ctx.caseClause());

        // Add the default clause if it exists.
        if (ctx.defaultClause() != null) {
            clauses.add(ctx.defaultClause());
        }

        // Preserve the original source order.
        clauses.sort(
                Comparator.comparingInt(
                        clause -> clause.getStart().getTokenIndex()
                )
        );

        List<ASTNode> cases = new ArrayList<>();

        for (ParserRuleContext clause : clauses) {
            if (clause instanceof JSParser.SwitchCaseContext) {
                cases.add(visit((JSParser.SwitchCaseContext) clause));
            } else if (clause instanceof JSParser.DefaultSwitchCaseContext) {
                cases.add(visit((JSParser.DefaultSwitchCaseContext) clause));
            }
        }

        return new SwitchStatement(discriminant, cases);
    }
    @Override
    public ASTNode visitSwitchCase(JSParser.SwitchCaseContext ctx) {

        ASTNode test = visit(ctx.expressionSequence());

        List<ASTNode> consequent = new ArrayList<>();

        for (JSParser.StatementContext statementCtx : ctx.statement()) {
            consequent.add(visit(statementCtx));
        }

        return new SwitchCase(test, consequent);
    }
    @Override
    public ASTNode visitDefaultSwitchCase(
            JSParser.DefaultSwitchCaseContext ctx
    ) {

        List<ASTNode> consequent = new ArrayList<>();

        for (JSParser.StatementContext statementCtx : ctx.statement()) {
            consequent.add(visit(statementCtx));
        }

        // null test represents the default clause.
        return new SwitchCase(null, consequent);
    }


    @Override
    public ASTNode visitTryStatement(
            JSParser.TryStatementContext ctx
    ) {
        return visit(ctx.tryStmt());
    }

    @Override
    public ASTNode visitTryStatementWithCatch(
            JSParser.TryStatementWithCatchContext ctx
    ) {

        BlockStatement block = buildFunctionBody(
                ctx.block()
        );

        CatchClause handler = (CatchClause) visit(
                ctx.catchClause()
        );

        BlockStatement finalizer = null;

        if (ctx.finallyClause() != null) {
            finalizer = (BlockStatement) visit(
                    ctx.finallyClause()
            );
        }

        return new TryStatement(
                block,
                handler,
                finalizer
        );
    }

    @Override
    public ASTNode visitTryStatementWithoutCatch(
            JSParser.TryStatementWithoutCatchContext ctx
    ) {

        BlockStatement block = buildFunctionBody(
                ctx.block()
        );

        BlockStatement finalizer = (BlockStatement) visit(
                ctx.finallyClause()
        );

        return new TryStatement(
                block,
                null,
                finalizer
        );
    }

    @Override
    public ASTNode visitCatchClauseNode(
            JSParser.CatchClauseNodeContext ctx
    ) {

        Identifier param = null;

        if (ctx.IDENTIFIER() != null) {
            param = new Identifier(
                    ctx.IDENTIFIER().getText()
            );
        }

        BlockStatement body = buildFunctionBody(
                ctx.block()
        );

        return new CatchClause(
                param,
                body
        );
    }

    @Override
    public ASTNode visitFinallyClauseNode(
            JSParser.FinallyClauseNodeContext ctx
    ) {

        return buildFunctionBody(
                ctx.block()
        );
    }
    @Override
    public ASTNode visitArrayLiteralNode(JSParser.ArrayLiteralNodeContext ctx) {
        List<ASTNode> elements = new ArrayList<>();
        boolean expectElement = true;

        for (org.antlr.v4.runtime.tree.ParseTree child : ctx.children) {
            if (child instanceof JSParser.ArgumentContext) {
                elements.add(visit(child));
                expectElement = false;
            } else if (child.getText().equals(",")) {
                if (expectElement) elements.add(null); // خانة فاضية: [1,,2]
                expectElement = true;
            }
        }

        return new ArrayExpression(elements);
    }
    @Override
    public ASTNode visitObjectLiteralNode(JSParser.ObjectLiteralNodeContext ctx) {
        List<ASTNode> properties = new ArrayList<>();
        for (JSParser.PropertyContext property : ctx.property()) {
            properties.add(visit(property));
        }
        return new ObjectExpression(properties);
    }

    // { a: 1 }
    @Override
    public ASTNode visitKeyValueProperty(JSParser.KeyValuePropertyContext ctx) {
        boolean computed = ctx.propertyKey() instanceof JSParser.ComputedPropertyKeyContext;
        return new Property(visit(ctx.propertyKey()), visit(ctx.expression()),
                "init", computed, false, false);
    }

    // { f() {} }
    @Override
    public ASTNode visitMethodProperty(JSParser.MethodPropertyContext ctx) {
        boolean computed = ctx.propertyKey() instanceof JSParser.ComputedPropertyKeyContext;
        ASTNode function = buildClassFunction(ctx.parameters(), ctx.block(),
                ctx.ASYNC() != null, ctx.MULTIPLY() != null);
        return new Property(visit(ctx.propertyKey()), function,
                "init", computed, true, false);
    }

    // { get x() {} }
    @Override
    public ASTNode visitGetterSetterProperty(JSParser.GetterSetterPropertyContext ctx) {
        boolean computed = ctx.propertyKey() instanceof JSParser.ComputedPropertyKeyContext;
        ASTNode function = buildClassFunction(ctx.parameters(), ctx.block(), false, false);
        return new Property(visit(ctx.propertyKey()), function,
                ctx.accessor().getText(), computed, false, false);
    }

    // { b }
    @Override
    public ASTNode visitShorthandProperty(JSParser.ShorthandPropertyContext ctx) {
        Identifier id = new Identifier(ctx.IDENTIFIER().getText());
        ASTNode value = ctx.expression() == null ? id
                : new AssignmentPattern(id, visit(ctx.expression()));
        return new Property(id, value, "init", false, false, true);
    }

    // { ...x }
    @Override
    public ASTNode visitSpreadProperty(JSParser.SpreadPropertyContext ctx) {
        return new SpreadElement(visit(ctx.expression()));
    }
    // `hello`
    @Override
    public ASTNode visitTemplateLiteralSimple(JSParser.TemplateLiteralSimpleContext ctx) {
        List<String> quasis = new ArrayList<>();
        quasis.add(cleanTemplatePart(ctx.TEMPLATE_LITERAL().getText()));
        return new TemplateLiteral(quasis, new ArrayList<>());
    }

    // `hi ${a} and ${b}`
    @Override
    public ASTNode visitTemplateLiteralWithExpressions(
            JSParser.TemplateLiteralWithExpressionsContext ctx) {
        List<String> quasis = new ArrayList<>();
        List<ASTNode> expressions = new ArrayList<>();

        quasis.add(cleanTemplatePart(ctx.TEMPLATE_HEAD().getText()));
        for (org.antlr.v4.runtime.tree.TerminalNode middle : ctx.TEMPLATE_MIDDLE()) {
            quasis.add(cleanTemplatePart(middle.getText()));
        }
        quasis.add(cleanTemplatePart(ctx.TEMPLATE_TAIL().getText()));

        for (JSParser.ExpressionSequenceContext expression : ctx.expressionSequence()) {
            expressions.add(visit(expression));
        }
        return new TemplateLiteral(quasis, expressions);
    }

    // بتشيل الرموز ` و ${ و } من أطراف النص
    private String cleanTemplatePart(String text) {
        if (text.startsWith("`") || text.startsWith("}")) text = text.substring(1);
        if (text.endsWith("${")) return text.substring(0, text.length() - 2);
        if (text.endsWith("`")) return text.substring(0, text.length() - 1);
        return text;
    }
    // let [x, y] = arr;   أو   let {a, b} = obj;
    @Override
    public ASTNode visitDestructuringDeclarator(JSParser.DestructuringDeclaratorContext ctx) {
        return new ast.VariableDeclarator(visit(ctx.pattern()), visit(ctx.expression()));
    }

    @Override
    public ASTNode visitArrayPattern(JSParser.ArrayPatternContext ctx) {
        return toPattern(visit(ctx.arrayLiteral()));
    }

    @Override
    public ASTNode visitObjectPattern(JSParser.ObjectPatternContext ctx) {
        return toPattern(visit(ctx.objectLiteral()));
    }

    // بيحول شكل المصفوفة أو الـ object لشكل pattern
    private ASTNode toPattern(ASTNode node) {
        if (node instanceof ArrayExpression array) {
            List<ASTNode> elements = new ArrayList<>();
            for (ASTNode element : array.getElements()) elements.add(toPattern(element));
            return new ArrayPattern(elements);
        }
        if (node instanceof ObjectExpression object) {
            List<ASTNode> properties = new ArrayList<>();
            for (ASTNode p : object.getProperties()) properties.add(toPattern(p));
            return new ObjectPattern(properties);
        }
        if (node instanceof Property p) {
            return new Property(p.getKey(), toPattern(p.getValue()), "init",
                    p.isComputed(), false, p.isShorthand());
        }
        if (node instanceof SpreadElement spread) {
            return new RestElement(toPattern(spread.getArgument()));
        }
        if (node instanceof AssignmentExpression a) {
            return new AssignmentPattern(toPattern(a.getLeft()), a.getRight());
        }
        return node;
    }

    // tag`hi`
    @Override
    public ASTNode visitTaggedTemplateExpression(JSParser.TaggedTemplateExpressionContext ctx) {
        return new TaggedTemplateExpression(visit(ctx.expression()), visit(ctx.templateLiteral()));
    }
}
