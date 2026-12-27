// Generated from C:/Users/Lenovo/Desktop/JSLexer/src/main/antlr4/JSParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link JSParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface JSParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link JSParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(JSParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(JSParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(JSParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#eos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEos(JSParser.EosContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#expressionSequence}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionSequence(JSParser.ExpressionSequenceContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(JSParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(JSParser.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#declarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarator(JSParser.DeclaratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#constDeclarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstDeclarator(JSParser.ConstDeclaratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#pattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPattern(JSParser.PatternContext ctx);
	/**
	 * Visit a parse tree produced by the {@code returnStmt}
	 * labeled alternative in {@link JSParser#jumpStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStmt(JSParser.ReturnStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code breakStmt}
	 * labeled alternative in {@link JSParser#jumpStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStmt(JSParser.BreakStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code continueStmt}
	 * labeled alternative in {@link JSParser#jumpStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStmt(JSParser.ContinueStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code throwStmt}
	 * labeled alternative in {@link JSParser#jumpStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThrowStmt(JSParser.ThrowStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#labelledStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLabelledStatement(JSParser.LabelledStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#switchStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchStatement(JSParser.SwitchStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#caseClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCaseClause(JSParser.CaseClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#defaultClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefaultClause(JSParser.DefaultClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#tryStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTryStatement(JSParser.TryStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#catchClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCatchClause(JSParser.CatchClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#finallyClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFinallyClause(JSParser.FinallyClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclaration(JSParser.FunctionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#functionExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionExpression(JSParser.FunctionExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#classDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclaration(JSParser.ClassDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#classExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassExpression(JSParser.ClassExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBody(JSParser.ClassBodyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code classAccessor}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassAccessor(JSParser.ClassAccessorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code classMethod}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassMethod(JSParser.ClassMethodContext ctx);
	/**
	 * Visit a parse tree produced by the {@code classField}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassField(JSParser.ClassFieldContext ctx);
	/**
	 * Visit a parse tree produced by the {@code staticBlock}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStaticBlock(JSParser.StaticBlockContext ctx);
	/**
	 * Visit a parse tree produced by the {@code classEmpty}
	 * labeled alternative in {@link JSParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassEmpty(JSParser.ClassEmptyContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#classKey}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassKey(JSParser.ClassKeyContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#arrowFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFunction(JSParser.ArrowFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#parameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameters(JSParser.ParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(JSParser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#restParameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRestParameter(JSParser.RestParameterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code whileLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileLoop(JSParser.WhileLoopContext ctx);
	/**
	 * Visit a parse tree produced by the {@code doWhileLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDoWhileLoop(JSParser.DoWhileLoopContext ctx);
	/**
	 * Visit a parse tree produced by the {@code forLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForLoop(JSParser.ForLoopContext ctx);
	/**
	 * Visit a parse tree produced by the {@code forInLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInLoop(JSParser.ForInLoopContext ctx);
	/**
	 * Visit a parse tree produced by the {@code forOfLoop}
	 * labeled alternative in {@link JSParser#loopStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForOfLoop(JSParser.ForOfLoopContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInit(JSParser.ForInitContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#forTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForTarget(JSParser.ForTargetContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#of}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOf(JSParser.OfContext ctx);
	/**
	 * Visit a parse tree produced by the {@code newExpr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewExpr(JSParser.NewExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrow}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrow(JSParser.ArrowContext ctx);
	/**
	 * Visit a parse tree produced by the {@code bitOr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitOr(JSParser.BitOrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code shift}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShift(JSParser.ShiftContext ctx);
	/**
	 * Visit a parse tree produced by the {@code unary}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnary(JSParser.UnaryContext ctx);
	/**
	 * Visit a parse tree produced by the {@code multiplicative}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplicative(JSParser.MultiplicativeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code optionalCall}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOptionalCall(JSParser.OptionalCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code functionExpr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionExpr(JSParser.FunctionExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code primaryExpr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryExpr(JSParser.PrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code yield}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitYield(JSParser.YieldContext ctx);
	/**
	 * Visit a parse tree produced by the {@code power}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPower(JSParser.PowerContext ctx);
	/**
	 * Visit a parse tree produced by the {@code postfix}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostfix(JSParser.PostfixContext ctx);
	/**
	 * Visit a parse tree produced by the {@code equality}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEquality(JSParser.EqualityContext ctx);
	/**
	 * Visit a parse tree produced by the {@code memberAccess}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMemberAccess(JSParser.MemberAccessContext ctx);
	/**
	 * Visit a parse tree produced by the {@code optionalIndex}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOptionalIndex(JSParser.OptionalIndexContext ctx);
	/**
	 * Visit a parse tree produced by the {@code assignment}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(JSParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code classExpr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassExpr(JSParser.ClassExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code logicalAnd}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalAnd(JSParser.LogicalAndContext ctx);
	/**
	 * Visit a parse tree produced by the {@code taggedTemplate}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTaggedTemplate(JSParser.TaggedTemplateContext ctx);
	/**
	 * Visit a parse tree produced by the {@code nullish}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNullish(JSParser.NullishContext ctx);
	/**
	 * Visit a parse tree produced by the {@code additive}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditive(JSParser.AdditiveContext ctx);
	/**
	 * Visit a parse tree produced by the {@code indexAccess}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIndexAccess(JSParser.IndexAccessContext ctx);
	/**
	 * Visit a parse tree produced by the {@code call}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCall(JSParser.CallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code bitAnd}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitAnd(JSParser.BitAndContext ctx);
	/**
	 * Visit a parse tree produced by the {@code bitXor}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitXor(JSParser.BitXorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code optionalMember}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOptionalMember(JSParser.OptionalMemberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code relational}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelational(JSParser.RelationalContext ctx);
	/**
	 * Visit a parse tree produced by the {@code logicalOr}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalOr(JSParser.LogicalOrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ternary}
	 * labeled alternative in {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTernary(JSParser.TernaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#ternaryElse}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTernaryElse(JSParser.TernaryElseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#newTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewTarget(JSParser.NewTargetContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArguments(JSParser.ArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgument(JSParser.ArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimary(JSParser.PrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#arrayLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayLiteral(JSParser.ArrayLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteral(JSParser.ObjectLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code keyValue}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeyValue(JSParser.KeyValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code method}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethod(JSParser.MethodContext ctx);
	/**
	 * Visit a parse tree produced by the {@code getterSetter}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGetterSetter(JSParser.GetterSetterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code shorthand}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShorthand(JSParser.ShorthandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code spread}
	 * labeled alternative in {@link JSParser#property}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpread(JSParser.SpreadContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#propertyKey}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyKey(JSParser.PropertyKeyContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#accessor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccessor(JSParser.AccessorContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#propertyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyName(JSParser.PropertyNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(JSParser.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#templateLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateLiteral(JSParser.TemplateLiteralContext ctx);
}