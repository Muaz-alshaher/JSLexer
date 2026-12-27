// Generated from C:/Users/Lenovo/Desktop/JSLexer/src/main/antlr4/JSParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link JSParser}.
 */
public interface JSParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link JSParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(JSParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(JSParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(JSParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(JSParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(JSParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(JSParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#eos}.
	 * @param ctx the parse tree
	 */
	void enterEos(JSParser.EosContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#eos}.
	 * @param ctx the parse tree
	 */
	void exitEos(JSParser.EosContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#expressionSequence}.
	 * @param ctx the parse tree
	 */
	void enterExpressionSequence(JSParser.ExpressionSequenceContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#expressionSequence}.
	 * @param ctx the parse tree
	 */
	void exitExpressionSequence(JSParser.ExpressionSequenceContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(JSParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(JSParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(JSParser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(JSParser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#declarator}.
	 * @param ctx the parse tree
	 */
	void enterDeclarator(JSParser.DeclaratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#declarator}.
	 * @param ctx the parse tree
	 */
	void exitDeclarator(JSParser.DeclaratorContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#constDeclarator}.
	 * @param ctx the parse tree
	 */
	void enterConstDeclarator(JSParser.ConstDeclaratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#constDeclarator}.
	 * @param ctx the parse tree
	 */
	void exitConstDeclarator(JSParser.ConstDeclaratorContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#pattern}.
	 * @param ctx the parse tree
	 */
	void enterPattern(JSParser.PatternContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#pattern}.
	 * @param ctx the parse tree
	 */
	void exitPattern(JSParser.PatternContext ctx);
	/**
	 * Enter a parse tree produced by the {@code returnStmt}
	 * labeled alternative in {@link JSParser#jumpStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStmt(JSParser.ReturnStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code returnStmt}
	 * labeled alternative in {@link JSParser#jumpStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStmt(JSParser.ReturnStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code breakStmt}
	 * labeled alternative in {@link JSParser#jumpStatement}.
	 * @param ctx the parse tree
	 */
	void enterBreakStmt(JSParser.BreakStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code breakStmt}
	 * labeled alternative in {@link JSParser#jumpStatement}.
	 * @param ctx the parse tree
	 */
	void exitBreakStmt(JSParser.BreakStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code continueStmt}
	 * labeled alternative in {@link JSParser#jumpStatement}.
	 * @param ctx the parse tree
	 */
	void enterContinueStmt(JSParser.ContinueStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code continueStmt}
	 * labeled alternative in {@link JSParser#jumpStatement}.
	 * @param ctx the parse tree
	 */
	void exitContinueStmt(JSParser.ContinueStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code throwStmt}
	 * labeled alternative in {@link JSParser#jumpStatement}.
	 * @param ctx the parse tree
	 */
	void enterThrowStmt(JSParser.ThrowStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code throwStmt}
	 * labeled alternative in {@link JSParser#jumpStatement}.
	 * @param ctx the parse tree
	 */
	void exitThrowStmt(JSParser.ThrowStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#labelledStatement}.
	 * @param ctx the parse tree
	 */
	void enterLabelledStatement(JSParser.LabelledStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#labelledStatement}.
	 * @param ctx the parse tree
	 */
	void exitLabelledStatement(JSParser.LabelledStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#switchStatement}.
	 * @param ctx the parse tree
	 */
	void enterSwitchStatement(JSParser.SwitchStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#switchStatement}.
	 * @param ctx the parse tree
	 */
	void exitSwitchStatement(JSParser.SwitchStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#caseClause}.
	 * @param ctx the parse tree
	 */
	void enterCaseClause(JSParser.CaseClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#caseClause}.
	 * @param ctx the parse tree
	 */
	void exitCaseClause(JSParser.CaseClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void enterDefaultClause(JSParser.DefaultClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void exitDefaultClause(JSParser.DefaultClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#tryStatement}.
	 * @param ctx the parse tree
	 */
	void enterTryStatement(JSParser.TryStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#tryStatement}.
	 * @param ctx the parse tree
	 */
	void exitTryStatement(JSParser.TryStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#catchClause}.
	 * @param ctx the parse tree
	 */
	void enterCatchClause(JSParser.CatchClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#catchClause}.
	 * @param ctx the parse tree
	 */
	void exitCatchClause(JSParser.CatchClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#finallyClause}.
	 * @param ctx the parse tree
	 */
	void enterFinallyClause(JSParser.FinallyClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#finallyClause}.
	 * @param ctx the parse tree
	 */
	void exitFinallyClause(JSParser.FinallyClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclaration(JSParser.FunctionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclaration(JSParser.FunctionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#functionExpression}.
	 * @param ctx the parse tree
	 */
	void enterFunctionExpression(JSParser.FunctionExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#functionExpression}.
	 * @param ctx the parse tree
	 */
	void exitFunctionExpression(JSParser.FunctionExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclaration(JSParser.ClassDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclaration(JSParser.ClassDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#classExpression}.
	 * @param ctx the parse tree
	 */
	void enterClassExpression(JSParser.ClassExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#classExpression}.
	 * @param ctx the parse tree
	 */
	void exitClassExpression(JSParser.ClassExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBody(JSParser.ClassBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBody(JSParser.ClassBodyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code classAccessor}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterClassAccessor(JSParser.ClassAccessorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code classAccessor}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitClassAccessor(JSParser.ClassAccessorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code classMethod}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterClassMethod(JSParser.ClassMethodContext ctx);
	/**
	 * Exit a parse tree produced by the {@code classMethod}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitClassMethod(JSParser.ClassMethodContext ctx);
	/**
	 * Enter a parse tree produced by the {@code classField}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterClassField(JSParser.ClassFieldContext ctx);
	/**
	 * Exit a parse tree produced by the {@code classField}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitClassField(JSParser.ClassFieldContext ctx);
	/**
	 * Enter a parse tree produced by the {@code staticBlock}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterStaticBlock(JSParser.StaticBlockContext ctx);
	/**
	 * Exit a parse tree produced by the {@code staticBlock}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitStaticBlock(JSParser.StaticBlockContext ctx);
	/**
	 * Enter a parse tree produced by the {@code classEmpty}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterClassEmpty(JSParser.ClassEmptyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code classEmpty}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitClassEmpty(JSParser.ClassEmptyContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#classKey}.
	 * @param ctx the parse tree
	 */
	void enterClassKey(JSParser.ClassKeyContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#classKey}.
	 * @param ctx the parse tree
	 */
	void exitClassKey(JSParser.ClassKeyContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void enterArrowFunction(JSParser.ArrowFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void exitArrowFunction(JSParser.ArrowFunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#parameters}.
	 * @param ctx the parse tree
	 */
	void enterParameters(JSParser.ParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#parameters}.
	 * @param ctx the parse tree
	 */
	void exitParameters(JSParser.ParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(JSParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(JSParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#restParameter}.
	 * @param ctx the parse tree
	 */
	void enterRestParameter(JSParser.RestParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#restParameter}.
	 * @param ctx the parse tree
	 */
	void exitRestParameter(JSParser.RestParameterContext ctx);
	/**
	 * Enter a parse tree produced by the {@code whileLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileLoop(JSParser.WhileLoopContext ctx);
	/**
	 * Exit a parse tree produced by the {@code whileLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileLoop(JSParser.WhileLoopContext ctx);
	/**
	 * Enter a parse tree produced by the {@code doWhileLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 */
	void enterDoWhileLoop(JSParser.DoWhileLoopContext ctx);
	/**
	 * Exit a parse tree produced by the {@code doWhileLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 */
	void exitDoWhileLoop(JSParser.DoWhileLoopContext ctx);
	/**
	 * Enter a parse tree produced by the {@code forLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 */
	void enterForLoop(JSParser.ForLoopContext ctx);
	/**
	 * Exit a parse tree produced by the {@code forLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 */
	void exitForLoop(JSParser.ForLoopContext ctx);
	/**
	 * Enter a parse tree produced by the {@code forInLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 */
	void enterForInLoop(JSParser.ForInLoopContext ctx);
	/**
	 * Exit a parse tree produced by the {@code forInLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 */
	void exitForInLoop(JSParser.ForInLoopContext ctx);
	/**
	 * Enter a parse tree produced by the {@code forOfLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 */
	void enterForOfLoop(JSParser.ForOfLoopContext ctx);
	/**
	 * Exit a parse tree produced by the {@code forOfLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 */
	void exitForOfLoop(JSParser.ForOfLoopContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForInit(JSParser.ForInitContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForInit(JSParser.ForInitContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#forTarget}.
	 * @param ctx the parse tree
	 */
	void enterForTarget(JSParser.ForTargetContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#forTarget}.
	 * @param ctx the parse tree
	 */
	void exitForTarget(JSParser.ForTargetContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#of}.
	 * @param ctx the parse tree
	 */
	void enterOf(JSParser.OfContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#of}.
	 * @param ctx the parse tree
	 */
	void exitOf(JSParser.OfContext ctx);
	/**
	 * Enter a parse tree produced by the {@code newExpr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterNewExpr(JSParser.NewExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code newExpr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitNewExpr(JSParser.NewExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arrow}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterArrow(JSParser.ArrowContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arrow}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitArrow(JSParser.ArrowContext ctx);
	/**
	 * Enter a parse tree produced by the {@code bitOr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterBitOr(JSParser.BitOrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code bitOr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitBitOr(JSParser.BitOrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code shift}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterShift(JSParser.ShiftContext ctx);
	/**
	 * Exit a parse tree produced by the {@code shift}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitShift(JSParser.ShiftContext ctx);
	/**
	 * Enter a parse tree produced by the {@code unary}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterUnary(JSParser.UnaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code unary}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitUnary(JSParser.UnaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code multiplicative}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterMultiplicative(JSParser.MultiplicativeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code multiplicative}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitMultiplicative(JSParser.MultiplicativeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code optionalCall}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOptionalCall(JSParser.OptionalCallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code optionalCall}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOptionalCall(JSParser.OptionalCallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code functionExpr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterFunctionExpr(JSParser.FunctionExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code functionExpr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitFunctionExpr(JSParser.FunctionExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code primaryExpr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryExpr(JSParser.PrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code primaryExpr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryExpr(JSParser.PrimaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code yield}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterYield(JSParser.YieldContext ctx);
	/**
	 * Exit a parse tree produced by the {@code yield}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitYield(JSParser.YieldContext ctx);
	/**
	 * Enter a parse tree produced by the {@code power}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPower(JSParser.PowerContext ctx);
	/**
	 * Exit a parse tree produced by the {@code power}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPower(JSParser.PowerContext ctx);
	/**
	 * Enter a parse tree produced by the {@code postfix}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPostfix(JSParser.PostfixContext ctx);
	/**
	 * Exit a parse tree produced by the {@code postfix}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPostfix(JSParser.PostfixContext ctx);
	/**
	 * Enter a parse tree produced by the {@code equality}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterEquality(JSParser.EqualityContext ctx);
	/**
	 * Exit a parse tree produced by the {@code equality}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitEquality(JSParser.EqualityContext ctx);
	/**
	 * Enter a parse tree produced by the {@code memberAccess}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterMemberAccess(JSParser.MemberAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code memberAccess}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitMemberAccess(JSParser.MemberAccessContext ctx);
	/**
	 * Enter a parse tree produced by the {@code optionalIndex}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOptionalIndex(JSParser.OptionalIndexContext ctx);
	/**
	 * Exit a parse tree produced by the {@code optionalIndex}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOptionalIndex(JSParser.OptionalIndexContext ctx);
	/**
	 * Enter a parse tree produced by the {@code assignment}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(JSParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code assignment}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(JSParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code classExpr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterClassExpr(JSParser.ClassExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code classExpr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitClassExpr(JSParser.ClassExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code logicalAnd}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalAnd(JSParser.LogicalAndContext ctx);
	/**
	 * Exit a parse tree produced by the {@code logicalAnd}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalAnd(JSParser.LogicalAndContext ctx);
	/**
	 * Enter a parse tree produced by the {@code taggedTemplate}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterTaggedTemplate(JSParser.TaggedTemplateContext ctx);
	/**
	 * Exit a parse tree produced by the {@code taggedTemplate}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitTaggedTemplate(JSParser.TaggedTemplateContext ctx);
	/**
	 * Enter a parse tree produced by the {@code nullish}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterNullish(JSParser.NullishContext ctx);
	/**
	 * Exit a parse tree produced by the {@code nullish}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitNullish(JSParser.NullishContext ctx);
	/**
	 * Enter a parse tree produced by the {@code additive}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAdditive(JSParser.AdditiveContext ctx);
	/**
	 * Exit a parse tree produced by the {@code additive}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAdditive(JSParser.AdditiveContext ctx);
	/**
	 * Enter a parse tree produced by the {@code indexAccess}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterIndexAccess(JSParser.IndexAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code indexAccess}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitIndexAccess(JSParser.IndexAccessContext ctx);
	/**
	 * Enter a parse tree produced by the {@code call}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterCall(JSParser.CallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code call}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitCall(JSParser.CallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code bitAnd}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterBitAnd(JSParser.BitAndContext ctx);
	/**
	 * Exit a parse tree produced by the {@code bitAnd}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitBitAnd(JSParser.BitAndContext ctx);
	/**
	 * Enter a parse tree produced by the {@code bitXor}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterBitXor(JSParser.BitXorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code bitXor}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitBitXor(JSParser.BitXorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code optionalMember}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOptionalMember(JSParser.OptionalMemberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code optionalMember}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOptionalMember(JSParser.OptionalMemberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code relational}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterRelational(JSParser.RelationalContext ctx);
	/**
	 * Exit a parse tree produced by the {@code relational}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitRelational(JSParser.RelationalContext ctx);
	/**
	 * Enter a parse tree produced by the {@code logicalOr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalOr(JSParser.LogicalOrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code logicalOr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalOr(JSParser.LogicalOrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ternary}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterTernary(JSParser.TernaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ternary}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitTernary(JSParser.TernaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#ternaryElse}.
	 * @param ctx the parse tree
	 */
	void enterTernaryElse(JSParser.TernaryElseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#ternaryElse}.
	 * @param ctx the parse tree
	 */
	void exitTernaryElse(JSParser.TernaryElseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#newTarget}.
	 * @param ctx the parse tree
	 */
	void enterNewTarget(JSParser.NewTargetContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#newTarget}.
	 * @param ctx the parse tree
	 */
	void exitNewTarget(JSParser.NewTargetContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterArguments(JSParser.ArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitArguments(JSParser.ArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#argument}.
	 * @param ctx the parse tree
	 */
	void enterArgument(JSParser.ArgumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#argument}.
	 * @param ctx the parse tree
	 */
	void exitArgument(JSParser.ArgumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPrimary(JSParser.PrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPrimary(JSParser.PrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void enterArrayLiteral(JSParser.ArrayLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void exitArrayLiteral(JSParser.ArrayLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void enterObjectLiteral(JSParser.ObjectLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void exitObjectLiteral(JSParser.ObjectLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code keyValue}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 */
	void enterKeyValue(JSParser.KeyValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code keyValue}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 */
	void exitKeyValue(JSParser.KeyValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code method}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 */
	void enterMethod(JSParser.MethodContext ctx);
	/**
	 * Exit a parse tree produced by the {@code method}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 */
	void exitMethod(JSParser.MethodContext ctx);
	/**
	 * Enter a parse tree produced by the {@code getterSetter}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 */
	void enterGetterSetter(JSParser.GetterSetterContext ctx);
	/**
	 * Exit a parse tree produced by the {@code getterSetter}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 */
	void exitGetterSetter(JSParser.GetterSetterContext ctx);
	/**
	 * Enter a parse tree produced by the {@code shorthand}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 */
	void enterShorthand(JSParser.ShorthandContext ctx);
	/**
	 * Exit a parse tree produced by the {@code shorthand}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 */
	void exitShorthand(JSParser.ShorthandContext ctx);
	/**
	 * Enter a parse tree produced by the {@code spread}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 */
	void enterSpread(JSParser.SpreadContext ctx);
	/**
	 * Exit a parse tree produced by the {@code spread}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 */
	void exitSpread(JSParser.SpreadContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#propertyKey}.
	 * @param ctx the parse tree
	 */
	void enterPropertyKey(JSParser.PropertyKeyContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#propertyKey}.
	 * @param ctx the parse tree
	 */
	void exitPropertyKey(JSParser.PropertyKeyContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#accessor}.
	 * @param ctx the parse tree
	 */
	void enterAccessor(JSParser.AccessorContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#accessor}.
	 * @param ctx the parse tree
	 */
	void exitAccessor(JSParser.AccessorContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void enterPropertyName(JSParser.PropertyNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void exitPropertyName(JSParser.PropertyNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(JSParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(JSParser.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#templateLiteral}.
	 * @param ctx the parse tree
	 */
	void enterTemplateLiteral(JSParser.TemplateLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#templateLiteral}.
	 * @param ctx the parse tree
	 */
	void exitTemplateLiteral(JSParser.TemplateLiteralContext ctx);
}