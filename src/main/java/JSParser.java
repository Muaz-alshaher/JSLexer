// Generated from C:/Users/Lenovo/Desktop/JSLexer/src/main/antlr4/JSParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class JSParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		STRING=1, MULTI_LINE_COMMENT=2, UNTERMINATED_STRING=3, UNTERMINATED_COMMENT=4, 
		TEMPLATE_LITERAL=5, TEMPLATE_HEAD=6, TEMPLATE_MIDDLE=7, TEMPLATE_TAIL=8, 
		UNTERMINATED_TEMPLATE=9, UNTERMINATED_TEMPLATE_SUBSTITUTION=10, SINGLE_LINE_COMMENT=11, 
		HASHBANG=12, REGEX=13, UNTERMINATED_REGEX=14, BREAK=15, CASE=16, CATCH=17, 
		CLASS=18, CONST=19, CONTINUE=20, DEFAULT=21, DELETE=22, DO=23, ELSE=24, 
		EXPORT=25, EXTENDS=26, FINALLY=27, FOR=28, FUNCTION=29, IF=30, IMPORT=31, 
		IN=32, INSTANCEOF=33, LET=34, NEW=35, RETURN=36, SUPER=37, SWITCH=38, 
		THIS=39, THROW=40, TRY=41, TYPEOF=42, VAR=43, VOID=44, WHILE=45, WITH=46, 
		YIELD=47, ASYNC=48, AWAIT=49, DEBUGGER=50, ENUM=51, STATIC=52, IMPLEMENTS=53, 
		INTERFACE=54, PACKAGE=55, PRIVATE=56, PROTECTED=57, PUBLIC=58, BOOLEAN=59, 
		NULL=60, BIGINT=61, HEX_NUMBER=62, OCTAL_NUMBER=63, BINARY_NUMBER=64, 
		FLOAT=65, INTEGER=66, INVALID_NUMBER=67, PLUS=68, MINUS=69, MULTIPLY=70, 
		DIVIDE=71, MODULO=72, POWER=73, INCREMENT=74, DECREMENT=75, ASSIGN=76, 
		PLUS_ASSIGN=77, MINUS_ASSIGN=78, MULTIPLY_ASSIGN=79, DIVIDE_ASSIGN=80, 
		MODULO_ASSIGN=81, POWER_ASSIGN=82, LSHIFT_ASSIGN=83, RSHIFT_ASSIGN=84, 
		URSHIFT_ASSIGN=85, BITAND_ASSIGN=86, BITOR_ASSIGN=87, BITXOR_ASSIGN=88, 
		AND_ASSIGN=89, OR_ASSIGN=90, NULLISH_ASSIGN=91, EQUAL=92, NOT_EQUAL=93, 
		STRICT_EQUAL=94, STRICT_NOT_EQUAL=95, LESS=96, GREATER=97, LESS_EQUAL=98, 
		GREATER_EQUAL=99, LOGICAL_AND=100, LOGICAL_OR=101, LOGICAL_NOT=102, NULLISH=103, 
		BITWISE_AND=104, BITWISE_OR=105, BITWISE_XOR=106, BITWISE_NOT=107, LSHIFT=108, 
		RSHIFT=109, URSHIFT=110, ARROW=111, ELLIPSIS=112, OPTIONAL_CHAINING=113, 
		QUESTION=114, COLON=115, DOT=116, COMMA=117, SEMI=118, LPAREN=119, RPAREN=120, 
		LBRACK=121, RBRACK=122, LBRACE=123, RBRACE=124, IDENTIFIER=125, PRIVATE_IDENTIFIER=126, 
		WS=127, ERROR_CHAR=128, SINGLE_STRING_CLOSE=129, SINGLE_STRING_DANGLING_ESCAPE=130, 
		SINGLE_STRING_NEWLINE=131, SINGLE_STRING_EOF=132, DOUBLE_STRING_CLOSE=133, 
		DOUBLE_STRING_DANGLING_ESCAPE=134, DOUBLE_STRING_NEWLINE=135, DOUBLE_STRING_EOF=136, 
		BLOCK_COMMENT_CLOSE=137, BLOCK_COMMENT_EOF=138, TEMPLATE_EXPR_START=139, 
		TEMPLATE_CLOSE=140, TEMPLATE_DANGLING_ESCAPE=141, TEMPLATE_EOF=142, EXPR_LBRACE=143, 
		EXPR_RBRACE=144, EXPR_WS=145, BLOCK_COMMENT_START=146, SINGLE_QUOTE_START=147, 
		DOUBLE_QUOTE_START=148;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_block = 2, RULE_eos = 3, RULE_expressionSequence = 4, 
		RULE_ifStatement = 5, RULE_variableDeclaration = 6, RULE_declarator = 7, 
		RULE_constDeclarator = 8, RULE_pattern = 9, RULE_jumpStatement = 10, RULE_labelledStatement = 11, 
		RULE_switchStatement = 12, RULE_caseClause = 13, RULE_defaultClause = 14, 
		RULE_tryStatement = 15, RULE_catchClause = 16, RULE_finallyClause = 17, 
		RULE_functionDeclaration = 18, RULE_functionExpression = 19, RULE_classDeclaration = 20, 
		RULE_classExpression = 21, RULE_classBody = 22, RULE_classMember = 23, 
		RULE_classKey = 24, RULE_arrowFunction = 25, RULE_parameters = 26, RULE_parameter = 27, 
		RULE_restParameter = 28, RULE_loopStatement = 29, RULE_forInit = 30, RULE_forTarget = 31, 
		RULE_of = 32, RULE_expression = 33, RULE_ternaryElse = 34, RULE_newTarget = 35, 
		RULE_arguments = 36, RULE_argument = 37, RULE_primary = 38, RULE_arrayLiteral = 39, 
		RULE_objectLiteral = 40, RULE_property = 41, RULE_propertyKey = 42, RULE_accessor = 43, 
		RULE_propertyName = 44, RULE_literal = 45, RULE_templateLiteral = 46;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "block", "eos", "expressionSequence", "ifStatement", 
			"variableDeclaration", "declarator", "constDeclarator", "pattern", "jumpStatement", 
			"labelledStatement", "switchStatement", "caseClause", "defaultClause", 
			"tryStatement", "catchClause", "finallyClause", "functionDeclaration", 
			"functionExpression", "classDeclaration", "classExpression", "classBody", 
			"classMember", "classKey", "arrowFunction", "parameters", "parameter", 
			"restParameter", "loopStatement", "forInit", "forTarget", "of", "expression", 
			"ternaryElse", "newTarget", "arguments", "argument", "primary", "arrayLiteral", 
			"objectLiteral", "property", "propertyKey", "accessor", "propertyName", 
			"literal", "templateLiteral"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, "'?.'", null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, "'*/'", null, "'${'", "'`'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "STRING", "MULTI_LINE_COMMENT", "UNTERMINATED_STRING", "UNTERMINATED_COMMENT", 
			"TEMPLATE_LITERAL", "TEMPLATE_HEAD", "TEMPLATE_MIDDLE", "TEMPLATE_TAIL", 
			"UNTERMINATED_TEMPLATE", "UNTERMINATED_TEMPLATE_SUBSTITUTION", "SINGLE_LINE_COMMENT", 
			"HASHBANG", "REGEX", "UNTERMINATED_REGEX", "BREAK", "CASE", "CATCH", 
			"CLASS", "CONST", "CONTINUE", "DEFAULT", "DELETE", "DO", "ELSE", "EXPORT", 
			"EXTENDS", "FINALLY", "FOR", "FUNCTION", "IF", "IMPORT", "IN", "INSTANCEOF", 
			"LET", "NEW", "RETURN", "SUPER", "SWITCH", "THIS", "THROW", "TRY", "TYPEOF", 
			"VAR", "VOID", "WHILE", "WITH", "YIELD", "ASYNC", "AWAIT", "DEBUGGER", 
			"ENUM", "STATIC", "IMPLEMENTS", "INTERFACE", "PACKAGE", "PRIVATE", "PROTECTED", 
			"PUBLIC", "BOOLEAN", "NULL", "BIGINT", "HEX_NUMBER", "OCTAL_NUMBER", 
			"BINARY_NUMBER", "FLOAT", "INTEGER", "INVALID_NUMBER", "PLUS", "MINUS", 
			"MULTIPLY", "DIVIDE", "MODULO", "POWER", "INCREMENT", "DECREMENT", "ASSIGN", 
			"PLUS_ASSIGN", "MINUS_ASSIGN", "MULTIPLY_ASSIGN", "DIVIDE_ASSIGN", "MODULO_ASSIGN", 
			"POWER_ASSIGN", "LSHIFT_ASSIGN", "RSHIFT_ASSIGN", "URSHIFT_ASSIGN", "BITAND_ASSIGN", 
			"BITOR_ASSIGN", "BITXOR_ASSIGN", "AND_ASSIGN", "OR_ASSIGN", "NULLISH_ASSIGN", 
			"EQUAL", "NOT_EQUAL", "STRICT_EQUAL", "STRICT_NOT_EQUAL", "LESS", "GREATER", 
			"LESS_EQUAL", "GREATER_EQUAL", "LOGICAL_AND", "LOGICAL_OR", "LOGICAL_NOT", 
			"NULLISH", "BITWISE_AND", "BITWISE_OR", "BITWISE_XOR", "BITWISE_NOT", 
			"LSHIFT", "RSHIFT", "URSHIFT", "ARROW", "ELLIPSIS", "OPTIONAL_CHAINING", 
			"QUESTION", "COLON", "DOT", "COMMA", "SEMI", "LPAREN", "RPAREN", "LBRACK", 
			"RBRACK", "LBRACE", "RBRACE", "IDENTIFIER", "PRIVATE_IDENTIFIER", "WS", 
			"ERROR_CHAR", "SINGLE_STRING_CLOSE", "SINGLE_STRING_DANGLING_ESCAPE", 
			"SINGLE_STRING_NEWLINE", "SINGLE_STRING_EOF", "DOUBLE_STRING_CLOSE", 
			"DOUBLE_STRING_DANGLING_ESCAPE", "DOUBLE_STRING_NEWLINE", "DOUBLE_STRING_EOF", 
			"BLOCK_COMMENT_CLOSE", "BLOCK_COMMENT_EOF", "TEMPLATE_EXPR_START", "TEMPLATE_CLOSE", 
			"TEMPLATE_DANGLING_ESCAPE", "TEMPLATE_EOF", "EXPR_LBRACE", "EXPR_RBRACE", 
			"EXPR_WS", "BLOCK_COMMENT_START", "SINGLE_QUOTE_START", "DOUBLE_QUOTE_START"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "JSParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }


	    // true when there is a line break between the previous token and the next one
	    private boolean lineBreakBefore() {
	        Token prev = _input.LT(-1);
	        Token next = _input.LT(1);
	        if (prev == null) return false;
	        int prevEndLine = prev.getLine();
	        String text = prev.getText();
	        for (int i = 0; text != null && i < text.length(); i++) {
	            if (text.charAt(i) == '\n') prevEndLine++;
	        }
	        return next.getLine() > prevEndLine;
	    }

	public JSParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(JSParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(97);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(94);
					statement();
					}
					} 
				}
				setState(99);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			setState(100);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public FunctionDeclarationContext functionDeclaration() {
			return getRuleContext(FunctionDeclarationContext.class,0);
		}
		public ClassDeclarationContext classDeclaration() {
			return getRuleContext(ClassDeclarationContext.class,0);
		}
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public IfStatementContext ifStatement() {
			return getRuleContext(IfStatementContext.class,0);
		}
		public LoopStatementContext loopStatement() {
			return getRuleContext(LoopStatementContext.class,0);
		}
		public JumpStatementContext jumpStatement() {
			return getRuleContext(JumpStatementContext.class,0);
		}
		public LabelledStatementContext labelledStatement() {
			return getRuleContext(LabelledStatementContext.class,0);
		}
		public SwitchStatementContext switchStatement() {
			return getRuleContext(SwitchStatementContext.class,0);
		}
		public TryStatementContext tryStatement() {
			return getRuleContext(TryStatementContext.class,0);
		}
		public ExpressionSequenceContext expressionSequence() {
			return getRuleContext(ExpressionSequenceContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(JSParser.SEMI, 0); }
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(119);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(102);
				block();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(103);
				functionDeclaration();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(104);
				classDeclaration();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(105);
				variableDeclaration();
				setState(106);
				eos();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(108);
				ifStatement();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(109);
				loopStatement();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(110);
				jumpStatement();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(111);
				labelledStatement();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(112);
				switchStatement();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(113);
				tryStatement();
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(114);
				if (!(_input.LT(1).getType() != LBRACE && _input.LT(1).getType() != FUNCTION && _input.LT(1).getType() != CLASS)) throw new FailedPredicateException(this, "_input.LT(1).getType() != LBRACE && _input.LT(1).getType() != FUNCTION && _input.LT(1).getType() != CLASS");
				setState(115);
				expressionSequence();
				setState(116);
				eos();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(118);
				match(SEMI);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(JSParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(JSParser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_block);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(121);
			match(LBRACE);
			setState(125);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(122);
					statement();
					}
					} 
				}
				setState(127);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			}
			setState(128);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EosContext extends ParserRuleContext {
		public TerminalNode SEMI() { return getToken(JSParser.SEMI, 0); }
		public EosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_eos; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterEos(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitEos(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitEos(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EosContext eos() throws RecognitionException {
		EosContext _localctx = new EosContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_eos);
		try {
			setState(134);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(130);
				match(SEMI);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(131);
				if (!(_input.LT(1).getType() == RBRACE)) throw new FailedPredicateException(this, "_input.LT(1).getType() == RBRACE");
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(132);
				if (!(_input.LT(1).getType() == EOF)) throw new FailedPredicateException(this, "_input.LT(1).getType() == EOF");
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(133);
				if (!(lineBreakBefore())) throw new FailedPredicateException(this, "lineBreakBefore()");
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionSequenceContext extends ParserRuleContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public ExpressionSequenceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expressionSequence; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterExpressionSequence(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitExpressionSequence(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitExpressionSequence(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionSequenceContext expressionSequence() throws RecognitionException {
		ExpressionSequenceContext _localctx = new ExpressionSequenceContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_expressionSequence);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(136);
			expression(0);
			setState(141);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(137);
					match(COMMA);
					setState(138);
					expression(0);
					}
					} 
				}
				setState(143);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(JSParser.IF, 0); }
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public ExpressionSequenceContext expressionSequence() {
			return getRuleContext(ExpressionSequenceContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(JSParser.ELSE, 0); }
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterIfStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitIfStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitIfStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_ifStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(144);
			match(IF);
			setState(145);
			match(LPAREN);
			setState(146);
			expressionSequence();
			setState(147);
			match(RPAREN);
			setState(148);
			statement();
			setState(151);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				{
				setState(149);
				match(ELSE);
				setState(150);
				statement();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationContext extends ParserRuleContext {
		public List<DeclaratorContext> declarator() {
			return getRuleContexts(DeclaratorContext.class);
		}
		public DeclaratorContext declarator(int i) {
			return getRuleContext(DeclaratorContext.class,i);
		}
		public TerminalNode VAR() { return getToken(JSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(JSParser.LET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public TerminalNode CONST() { return getToken(JSParser.CONST, 0); }
		public List<ConstDeclaratorContext> constDeclarator() {
			return getRuleContexts(ConstDeclaratorContext.class);
		}
		public ConstDeclaratorContext constDeclarator(int i) {
			return getRuleContext(ConstDeclaratorContext.class,i);
		}
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterVariableDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitVariableDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitVariableDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_variableDeclaration);
		int _la;
		try {
			int _alt;
			setState(171);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LET:
			case VAR:
				enterOuterAlt(_localctx, 1);
				{
				setState(153);
				_la = _input.LA(1);
				if ( !(_la==LET || _la==VAR) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(154);
				declarator();
				setState(159);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(155);
						match(COMMA);
						setState(156);
						declarator();
						}
						} 
					}
					setState(161);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
				}
				}
				break;
			case CONST:
				enterOuterAlt(_localctx, 2);
				{
				setState(162);
				match(CONST);
				setState(163);
				constDeclarator();
				setState(168);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(164);
						match(COMMA);
						setState(165);
						constDeclarator();
						}
						} 
					}
					setState(170);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaratorContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public PatternContext pattern() {
			return getRuleContext(PatternContext.class,0);
		}
		public DeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaratorContext declarator() throws RecognitionException {
		DeclaratorContext _localctx = new DeclaratorContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_declarator);
		try {
			setState(182);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(173);
				match(IDENTIFIER);
				setState(176);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
				case 1:
					{
					setState(174);
					match(ASSIGN);
					setState(175);
					expression(0);
					}
					break;
				}
				}
				break;
			case LBRACK:
			case LBRACE:
				enterOuterAlt(_localctx, 2);
				{
				setState(178);
				pattern();
				setState(179);
				match(ASSIGN);
				setState(180);
				expression(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstDeclaratorContext extends ParserRuleContext {
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public PatternContext pattern() {
			return getRuleContext(PatternContext.class,0);
		}
		public ConstDeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constDeclarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterConstDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitConstDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitConstDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstDeclaratorContext constDeclarator() throws RecognitionException {
		ConstDeclaratorContext _localctx = new ConstDeclaratorContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_constDeclarator);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(186);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				{
				setState(184);
				match(IDENTIFIER);
				}
				break;
			case LBRACK:
			case LBRACE:
				{
				setState(185);
				pattern();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(188);
			match(ASSIGN);
			setState(189);
			expression(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PatternContext extends ParserRuleContext {
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public PatternContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pattern; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterPattern(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitPattern(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitPattern(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PatternContext pattern() throws RecognitionException {
		PatternContext _localctx = new PatternContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_pattern);
		try {
			setState(193);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LBRACK:
				enterOuterAlt(_localctx, 1);
				{
				setState(191);
				arrayLiteral();
				}
				break;
			case LBRACE:
				enterOuterAlt(_localctx, 2);
				{
				setState(192);
				objectLiteral();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JumpStatementContext extends ParserRuleContext {
		public JumpStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jumpStatement; }
	 
		public JumpStatementContext() { }
		public void copyFrom(JumpStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BreakStmtContext extends JumpStatementContext {
		public TerminalNode BREAK() { return getToken(JSParser.BREAK, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public BreakStmtContext(JumpStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBreakStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBreakStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBreakStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStmtContext extends JumpStatementContext {
		public TerminalNode RETURN() { return getToken(JSParser.RETURN, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public ExpressionSequenceContext expressionSequence() {
			return getRuleContext(ExpressionSequenceContext.class,0);
		}
		public ReturnStmtContext(JumpStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterReturnStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitReturnStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitReturnStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ContinueStmtContext extends JumpStatementContext {
		public TerminalNode CONTINUE() { return getToken(JSParser.CONTINUE, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public ContinueStmtContext(JumpStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterContinueStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitContinueStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitContinueStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThrowStmtContext extends JumpStatementContext {
		public TerminalNode THROW() { return getToken(JSParser.THROW, 0); }
		public ExpressionSequenceContext expressionSequence() {
			return getRuleContext(ExpressionSequenceContext.class,0);
		}
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public ThrowStmtContext(JumpStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterThrowStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitThrowStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitThrowStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JumpStatementContext jumpStatement() throws RecognitionException {
		JumpStatementContext _localctx = new JumpStatementContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_jumpStatement);
		try {
			setState(217);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case RETURN:
				_localctx = new ReturnStmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(195);
				match(RETURN);
				setState(198);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
				case 1:
					{
					setState(196);
					if (!(!lineBreakBefore())) throw new FailedPredicateException(this, "!lineBreakBefore()");
					setState(197);
					expressionSequence();
					}
					break;
				}
				setState(200);
				eos();
				}
				break;
			case BREAK:
				_localctx = new BreakStmtContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(201);
				match(BREAK);
				setState(204);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
				case 1:
					{
					setState(202);
					if (!(!lineBreakBefore())) throw new FailedPredicateException(this, "!lineBreakBefore()");
					setState(203);
					match(IDENTIFIER);
					}
					break;
				}
				setState(206);
				eos();
				}
				break;
			case CONTINUE:
				_localctx = new ContinueStmtContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(207);
				match(CONTINUE);
				setState(210);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
				case 1:
					{
					setState(208);
					if (!(!lineBreakBefore())) throw new FailedPredicateException(this, "!lineBreakBefore()");
					setState(209);
					match(IDENTIFIER);
					}
					break;
				}
				setState(212);
				eos();
				}
				break;
			case THROW:
				_localctx = new ThrowStmtContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(213);
				match(THROW);
				setState(214);
				expressionSequence();
				setState(215);
				eos();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LabelledStatementContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(JSParser.COLON, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public LabelledStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_labelledStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterLabelledStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitLabelledStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitLabelledStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LabelledStatementContext labelledStatement() throws RecognitionException {
		LabelledStatementContext _localctx = new LabelledStatementContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_labelledStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(219);
			match(IDENTIFIER);
			setState(220);
			match(COLON);
			setState(221);
			statement();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SwitchStatementContext extends ParserRuleContext {
		public TerminalNode SWITCH() { return getToken(JSParser.SWITCH, 0); }
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public ExpressionSequenceContext expressionSequence() {
			return getRuleContext(ExpressionSequenceContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(JSParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(JSParser.RBRACE, 0); }
		public List<CaseClauseContext> caseClause() {
			return getRuleContexts(CaseClauseContext.class);
		}
		public CaseClauseContext caseClause(int i) {
			return getRuleContext(CaseClauseContext.class,i);
		}
		public DefaultClauseContext defaultClause() {
			return getRuleContext(DefaultClauseContext.class,0);
		}
		public SwitchStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_switchStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterSwitchStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitSwitchStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitSwitchStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SwitchStatementContext switchStatement() throws RecognitionException {
		SwitchStatementContext _localctx = new SwitchStatementContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_switchStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(223);
			match(SWITCH);
			setState(224);
			match(LPAREN);
			setState(225);
			expressionSequence();
			setState(226);
			match(RPAREN);
			setState(227);
			match(LBRACE);
			setState(231);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CASE) {
				{
				{
				setState(228);
				caseClause();
				}
				}
				setState(233);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(241);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DEFAULT) {
				{
				setState(234);
				defaultClause();
				setState(238);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CASE) {
					{
					{
					setState(235);
					caseClause();
					}
					}
					setState(240);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(243);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CaseClauseContext extends ParserRuleContext {
		public TerminalNode CASE() { return getToken(JSParser.CASE, 0); }
		public ExpressionSequenceContext expressionSequence() {
			return getRuleContext(ExpressionSequenceContext.class,0);
		}
		public TerminalNode COLON() { return getToken(JSParser.COLON, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public CaseClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_caseClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterCaseClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitCaseClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitCaseClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CaseClauseContext caseClause() throws RecognitionException {
		CaseClauseContext _localctx = new CaseClauseContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_caseClause);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(245);
			match(CASE);
			setState(246);
			expressionSequence();
			setState(247);
			match(COLON);
			setState(251);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(248);
					statement();
					}
					} 
				}
				setState(253);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefaultClauseContext extends ParserRuleContext {
		public TerminalNode DEFAULT() { return getToken(JSParser.DEFAULT, 0); }
		public TerminalNode COLON() { return getToken(JSParser.COLON, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public DefaultClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_defaultClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterDefaultClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitDefaultClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitDefaultClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefaultClauseContext defaultClause() throws RecognitionException {
		DefaultClauseContext _localctx = new DefaultClauseContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_defaultClause);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(254);
			match(DEFAULT);
			setState(255);
			match(COLON);
			setState(259);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(256);
					statement();
					}
					} 
				}
				setState(261);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TryStatementContext extends ParserRuleContext {
		public TerminalNode TRY() { return getToken(JSParser.TRY, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public CatchClauseContext catchClause() {
			return getRuleContext(CatchClauseContext.class,0);
		}
		public FinallyClauseContext finallyClause() {
			return getRuleContext(FinallyClauseContext.class,0);
		}
		public TryStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tryStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterTryStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitTryStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitTryStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TryStatementContext tryStatement() throws RecognitionException {
		TryStatementContext _localctx = new TryStatementContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_tryStatement);
		try {
			setState(272);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(262);
				match(TRY);
				setState(263);
				block();
				setState(264);
				catchClause();
				setState(266);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
				case 1:
					{
					setState(265);
					finallyClause();
					}
					break;
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(268);
				match(TRY);
				setState(269);
				block();
				setState(270);
				finallyClause();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CatchClauseContext extends ParserRuleContext {
		public TerminalNode CATCH() { return getToken(JSParser.CATCH, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public CatchClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_catchClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterCatchClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitCatchClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitCatchClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CatchClauseContext catchClause() throws RecognitionException {
		CatchClauseContext _localctx = new CatchClauseContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_catchClause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(274);
			match(CATCH);
			setState(278);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LPAREN) {
				{
				setState(275);
				match(LPAREN);
				setState(276);
				match(IDENTIFIER);
				setState(277);
				match(RPAREN);
				}
			}

			setState(280);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FinallyClauseContext extends ParserRuleContext {
		public TerminalNode FINALLY() { return getToken(JSParser.FINALLY, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public FinallyClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_finallyClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterFinallyClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitFinallyClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitFinallyClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FinallyClauseContext finallyClause() throws RecognitionException {
		FinallyClauseContext _localctx = new FinallyClauseContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_finallyClause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(282);
			match(FINALLY);
			setState(283);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclarationContext extends ParserRuleContext {
		public TerminalNode FUNCTION() { return getToken(JSParser.FUNCTION, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public TerminalNode MULTIPLY() { return getToken(JSParser.MULTIPLY, 0); }
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public FunctionDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterFunctionDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitFunctionDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitFunctionDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDeclarationContext functionDeclaration() throws RecognitionException {
		FunctionDeclarationContext _localctx = new FunctionDeclarationContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_functionDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(286);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASYNC) {
				{
				setState(285);
				match(ASYNC);
				}
			}

			setState(288);
			match(FUNCTION);
			setState(290);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==MULTIPLY) {
				{
				setState(289);
				match(MULTIPLY);
				}
			}

			setState(292);
			match(IDENTIFIER);
			setState(293);
			match(LPAREN);
			setState(295);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 112)) & ~0x3f) == 0 && ((1L << (_la - 112)) & 10753L) != 0)) {
				{
				setState(294);
				parameters();
				}
			}

			setState(297);
			match(RPAREN);
			setState(298);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionExpressionContext extends ParserRuleContext {
		public TerminalNode FUNCTION() { return getToken(JSParser.FUNCTION, 0); }
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public TerminalNode MULTIPLY() { return getToken(JSParser.MULTIPLY, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public FunctionExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterFunctionExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitFunctionExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitFunctionExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionExpressionContext functionExpression() throws RecognitionException {
		FunctionExpressionContext _localctx = new FunctionExpressionContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_functionExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(301);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASYNC) {
				{
				setState(300);
				match(ASYNC);
				}
			}

			setState(303);
			match(FUNCTION);
			setState(305);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==MULTIPLY) {
				{
				setState(304);
				match(MULTIPLY);
				}
			}

			setState(308);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(307);
				match(IDENTIFIER);
				}
			}

			setState(310);
			match(LPAREN);
			setState(312);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 112)) & ~0x3f) == 0 && ((1L << (_la - 112)) & 10753L) != 0)) {
				{
				setState(311);
				parameters();
				}
			}

			setState(314);
			match(RPAREN);
			setState(315);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclarationContext extends ParserRuleContext {
		public TerminalNode CLASS() { return getToken(JSParser.CLASS, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public ClassBodyContext classBody() {
			return getRuleContext(ClassBodyContext.class,0);
		}
		public TerminalNode EXTENDS() { return getToken(JSParser.EXTENDS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ClassDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassDeclarationContext classDeclaration() throws RecognitionException {
		ClassDeclarationContext _localctx = new ClassDeclarationContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_classDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(317);
			match(CLASS);
			setState(318);
			match(IDENTIFIER);
			setState(321);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(319);
				match(EXTENDS);
				setState(320);
				expression(0);
				}
			}

			setState(323);
			classBody();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassExpressionContext extends ParserRuleContext {
		public TerminalNode CLASS() { return getToken(JSParser.CLASS, 0); }
		public ClassBodyContext classBody() {
			return getRuleContext(ClassBodyContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode EXTENDS() { return getToken(JSParser.EXTENDS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ClassExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassExpressionContext classExpression() throws RecognitionException {
		ClassExpressionContext _localctx = new ClassExpressionContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_classExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(325);
			match(CLASS);
			setState(327);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(326);
				match(IDENTIFIER);
				}
			}

			setState(331);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(329);
				match(EXTENDS);
				setState(330);
				expression(0);
				}
			}

			setState(333);
			classBody();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassBodyContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(JSParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(JSParser.RBRACE, 0); }
		public List<ClassMemberContext> classMember() {
			return getRuleContexts(ClassMemberContext.class);
		}
		public ClassMemberContext classMember(int i) {
			return getRuleContext(ClassMemberContext.class,i);
		}
		public ClassBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassBodyContext classBody() throws RecognitionException {
		ClassBodyContext _localctx = new ClassBodyContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_classBody);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(335);
			match(LBRACE);
			setState(339);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,35,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(336);
					classMember();
					}
					} 
				}
				setState(341);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,35,_ctx);
			}
			setState(342);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassMemberContext extends ParserRuleContext {
		public ClassMemberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classMember; }
	 
		public ClassMemberContext() { }
		public void copyFrom(ClassMemberContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassMethodContext extends ClassMemberContext {
		public ClassKeyContext classKey() {
			return getRuleContext(ClassKeyContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode STATIC() { return getToken(JSParser.STATIC, 0); }
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public TerminalNode MULTIPLY() { return getToken(JSParser.MULTIPLY, 0); }
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public ClassMethodContext(ClassMemberContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassMethod(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassMethod(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StaticBlockContext extends ClassMemberContext {
		public TerminalNode STATIC() { return getToken(JSParser.STATIC, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public StaticBlockContext(ClassMemberContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterStaticBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitStaticBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitStaticBlock(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassAccessorContext extends ClassMemberContext {
		public AccessorContext accessor() {
			return getRuleContext(AccessorContext.class,0);
		}
		public ClassKeyContext classKey() {
			return getRuleContext(ClassKeyContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode STATIC() { return getToken(JSParser.STATIC, 0); }
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public ClassAccessorContext(ClassMemberContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassAccessor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassAccessor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassAccessor(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassEmptyContext extends ClassMemberContext {
		public TerminalNode SEMI() { return getToken(JSParser.SEMI, 0); }
		public ClassEmptyContext(ClassMemberContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassEmpty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassEmpty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassEmpty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassFieldContext extends ClassMemberContext {
		public ClassKeyContext classKey() {
			return getRuleContext(ClassKeyContext.class,0);
		}
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public TerminalNode STATIC() { return getToken(JSParser.STATIC, 0); }
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ClassFieldContext(ClassMemberContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassField(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassField(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassField(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassMemberContext classMember() throws RecognitionException {
		ClassMemberContext _localctx = new ClassMemberContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_classMember);
		int _la;
		try {
			setState(386);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,44,_ctx) ) {
			case 1:
				_localctx = new ClassAccessorContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(345);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,36,_ctx) ) {
				case 1:
					{
					setState(344);
					match(STATIC);
					}
					break;
				}
				setState(347);
				accessor();
				setState(348);
				classKey();
				setState(349);
				match(LPAREN);
				setState(351);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 112)) & ~0x3f) == 0 && ((1L << (_la - 112)) & 10753L) != 0)) {
					{
					setState(350);
					parameters();
					}
				}

				setState(353);
				match(RPAREN);
				setState(354);
				block();
				}
				break;
			case 2:
				_localctx = new ClassMethodContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(357);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,38,_ctx) ) {
				case 1:
					{
					setState(356);
					match(STATIC);
					}
					break;
				}
				setState(360);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,39,_ctx) ) {
				case 1:
					{
					setState(359);
					match(ASYNC);
					}
					break;
				}
				setState(363);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==MULTIPLY) {
					{
					setState(362);
					match(MULTIPLY);
					}
				}

				setState(365);
				classKey();
				setState(366);
				match(LPAREN);
				setState(368);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 112)) & ~0x3f) == 0 && ((1L << (_la - 112)) & 10753L) != 0)) {
					{
					setState(367);
					parameters();
					}
				}

				setState(370);
				match(RPAREN);
				setState(371);
				block();
				}
				break;
			case 3:
				_localctx = new ClassFieldContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(374);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,42,_ctx) ) {
				case 1:
					{
					setState(373);
					match(STATIC);
					}
					break;
				}
				setState(376);
				classKey();
				setState(379);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,43,_ctx) ) {
				case 1:
					{
					setState(377);
					match(ASSIGN);
					setState(378);
					expression(0);
					}
					break;
				}
				setState(381);
				eos();
				}
				break;
			case 4:
				_localctx = new StaticBlockContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(383);
				match(STATIC);
				setState(384);
				block();
				}
				break;
			case 5:
				_localctx = new ClassEmptyContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(385);
				match(SEMI);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassKeyContext extends ParserRuleContext {
		public PropertyKeyContext propertyKey() {
			return getRuleContext(PropertyKeyContext.class,0);
		}
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(JSParser.PRIVATE_IDENTIFIER, 0); }
		public ClassKeyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classKey; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassKey(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassKey(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassKey(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassKeyContext classKey() throws RecognitionException {
		ClassKeyContext _localctx = new ClassKeyContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_classKey);
		try {
			setState(390);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,45,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(388);
				propertyKey();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(389);
				match(PRIVATE_IDENTIFIER);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrowFunctionContext extends ParserRuleContext {
		public TerminalNode ARROW() { return getToken(JSParser.ARROW, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public ArrowFunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrowFunction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterArrowFunction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitArrowFunction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitArrowFunction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrowFunctionContext arrowFunction() throws RecognitionException {
		ArrowFunctionContext _localctx = new ArrowFunctionContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_arrowFunction);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(393);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASYNC) {
				{
				setState(392);
				match(ASYNC);
				}
			}

			setState(401);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				{
				setState(395);
				match(IDENTIFIER);
				}
				break;
			case LPAREN:
				{
				setState(396);
				match(LPAREN);
				setState(398);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 112)) & ~0x3f) == 0 && ((1L << (_la - 112)) & 10753L) != 0)) {
					{
					setState(397);
					parameters();
					}
				}

				setState(400);
				match(RPAREN);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(403);
			match(ARROW);
			setState(406);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,49,_ctx) ) {
			case 1:
				{
				setState(404);
				block();
				}
				break;
			case 2:
				{
				setState(405);
				expression(0);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParametersContext extends ParserRuleContext {
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public RestParameterContext restParameter() {
			return getRuleContext(RestParameterContext.class,0);
		}
		public ParametersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameters; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterParameters(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitParameters(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitParameters(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParametersContext parameters() throws RecognitionException {
		ParametersContext _localctx = new ParametersContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_parameters);
		try {
			int _alt;
			setState(422);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LBRACK:
			case LBRACE:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(408);
				parameter();
				setState(413);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,50,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(409);
						match(COMMA);
						setState(410);
						parameter();
						}
						} 
					}
					setState(415);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,50,_ctx);
				}
				setState(419);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,51,_ctx) ) {
				case 1:
					{
					setState(416);
					match(COMMA);
					setState(417);
					restParameter();
					}
					break;
				case 2:
					{
					setState(418);
					match(COMMA);
					}
					break;
				}
				}
				break;
			case ELLIPSIS:
				enterOuterAlt(_localctx, 2);
				{
				setState(421);
				restParameter();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public PatternContext pattern() {
			return getRuleContext(PatternContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterContext parameter() throws RecognitionException {
		ParameterContext _localctx = new ParameterContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_parameter);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(426);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				{
				setState(424);
				match(IDENTIFIER);
				}
				break;
			case LBRACK:
			case LBRACE:
				{
				setState(425);
				pattern();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(430);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(428);
				match(ASSIGN);
				setState(429);
				expression(0);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RestParameterContext extends ParserRuleContext {
		public TerminalNode ELLIPSIS() { return getToken(JSParser.ELLIPSIS, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public RestParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_restParameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterRestParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitRestParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitRestParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RestParameterContext restParameter() throws RecognitionException {
		RestParameterContext _localctx = new RestParameterContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_restParameter);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(432);
			match(ELLIPSIS);
			setState(433);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LoopStatementContext extends ParserRuleContext {
		public LoopStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_loopStatement; }
	 
		public LoopStatementContext() { }
		public void copyFrom(LoopStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class WhileLoopContext extends LoopStatementContext {
		public TerminalNode WHILE() { return getToken(JSParser.WHILE, 0); }
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public ExpressionSequenceContext expressionSequence() {
			return getRuleContext(ExpressionSequenceContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public WhileLoopContext(LoopStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterWhileLoop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitWhileLoop(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitWhileLoop(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForInLoopContext extends LoopStatementContext {
		public TerminalNode FOR() { return getToken(JSParser.FOR, 0); }
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public ForTargetContext forTarget() {
			return getRuleContext(ForTargetContext.class,0);
		}
		public TerminalNode IN() { return getToken(JSParser.IN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ForInLoopContext(LoopStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForInLoop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForInLoop(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForInLoop(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForOfLoopContext extends LoopStatementContext {
		public TerminalNode FOR() { return getToken(JSParser.FOR, 0); }
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public ForTargetContext forTarget() {
			return getRuleContext(ForTargetContext.class,0);
		}
		public OfContext of() {
			return getRuleContext(OfContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public TerminalNode AWAIT() { return getToken(JSParser.AWAIT, 0); }
		public ForOfLoopContext(LoopStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForOfLoop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForOfLoop(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForOfLoop(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DoWhileLoopContext extends LoopStatementContext {
		public TerminalNode DO() { return getToken(JSParser.DO, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public TerminalNode WHILE() { return getToken(JSParser.WHILE, 0); }
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public ExpressionSequenceContext expressionSequence() {
			return getRuleContext(ExpressionSequenceContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public TerminalNode SEMI() { return getToken(JSParser.SEMI, 0); }
		public DoWhileLoopContext(LoopStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterDoWhileLoop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitDoWhileLoop(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitDoWhileLoop(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForLoopContext extends LoopStatementContext {
		public TerminalNode FOR() { return getToken(JSParser.FOR, 0); }
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public List<TerminalNode> SEMI() { return getTokens(JSParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(JSParser.SEMI, i);
		}
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ForInitContext forInit() {
			return getRuleContext(ForInitContext.class,0);
		}
		public List<ExpressionSequenceContext> expressionSequence() {
			return getRuleContexts(ExpressionSequenceContext.class);
		}
		public ExpressionSequenceContext expressionSequence(int i) {
			return getRuleContext(ExpressionSequenceContext.class,i);
		}
		public ForLoopContext(LoopStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForLoop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForLoop(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForLoop(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LoopStatementContext loopStatement() throws RecognitionException {
		LoopStatementContext _localctx = new LoopStatementContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_loopStatement);
		int _la;
		try {
			setState(484);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,60,_ctx) ) {
			case 1:
				_localctx = new WhileLoopContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(435);
				match(WHILE);
				setState(436);
				match(LPAREN);
				setState(437);
				expressionSequence();
				setState(438);
				match(RPAREN);
				setState(439);
				statement();
				}
				break;
			case 2:
				_localctx = new DoWhileLoopContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(441);
				match(DO);
				setState(442);
				statement();
				setState(443);
				match(WHILE);
				setState(444);
				match(LPAREN);
				setState(445);
				expressionSequence();
				setState(446);
				match(RPAREN);
				setState(448);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,55,_ctx) ) {
				case 1:
					{
					setState(447);
					match(SEMI);
					}
					break;
				}
				}
				break;
			case 3:
				_localctx = new ForLoopContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(450);
				match(FOR);
				setState(451);
				match(LPAREN);
				setState(453);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -575444064283123614L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 3062456817582869559L) != 0)) {
					{
					setState(452);
					forInit();
					}
				}

				setState(455);
				match(SEMI);
				setState(457);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -575452877556539294L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 3062456817582869559L) != 0)) {
					{
					setState(456);
					expressionSequence();
					}
				}

				setState(459);
				match(SEMI);
				setState(461);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -575452877556539294L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 3062456817582869559L) != 0)) {
					{
					setState(460);
					expressionSequence();
					}
				}

				setState(463);
				match(RPAREN);
				setState(464);
				statement();
				}
				break;
			case 4:
				_localctx = new ForInLoopContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(465);
				match(FOR);
				setState(466);
				match(LPAREN);
				setState(467);
				forTarget();
				setState(468);
				match(IN);
				setState(469);
				expression(0);
				setState(470);
				match(RPAREN);
				setState(471);
				statement();
				}
				break;
			case 5:
				_localctx = new ForOfLoopContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(473);
				match(FOR);
				setState(475);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==AWAIT) {
					{
					setState(474);
					match(AWAIT);
					}
				}

				setState(477);
				match(LPAREN);
				setState(478);
				forTarget();
				setState(479);
				of();
				setState(480);
				expression(0);
				setState(481);
				match(RPAREN);
				setState(482);
				statement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForInitContext extends ParserRuleContext {
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public ExpressionSequenceContext expressionSequence() {
			return getRuleContext(ExpressionSequenceContext.class,0);
		}
		public ForInitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forInit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForInit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForInit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForInit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForInitContext forInit() throws RecognitionException {
		ForInitContext _localctx = new ForInitContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_forInit);
		try {
			setState(488);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CONST:
			case LET:
			case VAR:
				enterOuterAlt(_localctx, 1);
				{
				setState(486);
				variableDeclaration();
				}
				break;
			case STRING:
			case TEMPLATE_LITERAL:
			case TEMPLATE_HEAD:
			case REGEX:
			case CLASS:
			case DELETE:
			case FUNCTION:
			case NEW:
			case SUPER:
			case THIS:
			case TYPEOF:
			case VOID:
			case YIELD:
			case ASYNC:
			case AWAIT:
			case BOOLEAN:
			case NULL:
			case BIGINT:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case PLUS:
			case MINUS:
			case INCREMENT:
			case DECREMENT:
			case LOGICAL_NOT:
			case BITWISE_NOT:
			case LPAREN:
			case LBRACK:
			case LBRACE:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(487);
				expressionSequence();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForTargetContext extends ParserRuleContext {
		public TerminalNode VAR() { return getToken(JSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(JSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(JSParser.CONST, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public PatternContext pattern() {
			return getRuleContext(PatternContext.class,0);
		}
		public ForTargetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forTarget; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForTarget(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForTarget(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForTarget(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForTargetContext forTarget() throws RecognitionException {
		ForTargetContext _localctx = new ForTargetContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_forTarget);
		int _la;
		try {
			setState(496);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CONST:
			case LET:
			case VAR:
				enterOuterAlt(_localctx, 1);
				{
				setState(490);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 8813273415680L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(493);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case IDENTIFIER:
					{
					setState(491);
					match(IDENTIFIER);
					}
					break;
				case LBRACK:
				case LBRACE:
					{
					setState(492);
					pattern();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				break;
			case IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(495);
				match(IDENTIFIER);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OfContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public OfContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_of; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterOf(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitOf(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitOf(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OfContext of() throws RecognitionException {
		OfContext _localctx = new OfContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_of);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(498);
			if (!(_input.LT(1).getText().equals("of"))) throw new FailedPredicateException(this, "_input.LT(1).getText().equals(\"of\")");
			setState(499);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	 
		public ExpressionContext() { }
		public void copyFrom(ExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewExprContext extends ExpressionContext {
		public TerminalNode NEW() { return getToken(JSParser.NEW, 0); }
		public NewTargetContext newTarget() {
			return getRuleContext(NewTargetContext.class,0);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public NewExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterNewExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitNewExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitNewExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrowContext extends ExpressionContext {
		public ArrowFunctionContext arrowFunction() {
			return getRuleContext(ArrowFunctionContext.class,0);
		}
		public ArrowContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterArrow(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitArrow(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitArrow(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BitOrContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode BITWISE_OR() { return getToken(JSParser.BITWISE_OR, 0); }
		public BitOrContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBitOr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBitOr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBitOr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ShiftContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LSHIFT() { return getToken(JSParser.LSHIFT, 0); }
		public TerminalNode RSHIFT() { return getToken(JSParser.RSHIFT, 0); }
		public TerminalNode URSHIFT() { return getToken(JSParser.URSHIFT, 0); }
		public ShiftContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterShift(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitShift(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitShift(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UnaryContext extends ExpressionContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode INCREMENT() { return getToken(JSParser.INCREMENT, 0); }
		public TerminalNode DECREMENT() { return getToken(JSParser.DECREMENT, 0); }
		public TerminalNode PLUS() { return getToken(JSParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(JSParser.MINUS, 0); }
		public TerminalNode LOGICAL_NOT() { return getToken(JSParser.LOGICAL_NOT, 0); }
		public TerminalNode BITWISE_NOT() { return getToken(JSParser.BITWISE_NOT, 0); }
		public TerminalNode TYPEOF() { return getToken(JSParser.TYPEOF, 0); }
		public TerminalNode VOID() { return getToken(JSParser.VOID, 0); }
		public TerminalNode DELETE() { return getToken(JSParser.DELETE, 0); }
		public TerminalNode AWAIT() { return getToken(JSParser.AWAIT, 0); }
		public UnaryContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterUnary(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitUnary(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitUnary(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MultiplicativeContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode MULTIPLY() { return getToken(JSParser.MULTIPLY, 0); }
		public TerminalNode DIVIDE() { return getToken(JSParser.DIVIDE, 0); }
		public TerminalNode MODULO() { return getToken(JSParser.MODULO, 0); }
		public MultiplicativeContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterMultiplicative(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitMultiplicative(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitMultiplicative(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OptionalCallContext extends ExpressionContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode OPTIONAL_CHAINING() { return getToken(JSParser.OPTIONAL_CHAINING, 0); }
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public OptionalCallContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterOptionalCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitOptionalCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitOptionalCall(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionExprContext extends ExpressionContext {
		public FunctionExpressionContext functionExpression() {
			return getRuleContext(FunctionExpressionContext.class,0);
		}
		public FunctionExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterFunctionExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitFunctionExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitFunctionExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryExprContext extends ExpressionContext {
		public PrimaryContext primary() {
			return getRuleContext(PrimaryContext.class,0);
		}
		public PrimaryExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterPrimaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitPrimaryExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitPrimaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class YieldContext extends ExpressionContext {
		public TerminalNode YIELD() { return getToken(JSParser.YIELD, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode MULTIPLY() { return getToken(JSParser.MULTIPLY, 0); }
		public YieldContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterYield(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitYield(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitYield(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PowerContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode POWER() { return getToken(JSParser.POWER, 0); }
		public PowerContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterPower(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitPower(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitPower(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PostfixContext extends ExpressionContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode INCREMENT() { return getToken(JSParser.INCREMENT, 0); }
		public TerminalNode DECREMENT() { return getToken(JSParser.DECREMENT, 0); }
		public PostfixContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterPostfix(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitPostfix(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitPostfix(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EqualityContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode EQUAL() { return getToken(JSParser.EQUAL, 0); }
		public TerminalNode NOT_EQUAL() { return getToken(JSParser.NOT_EQUAL, 0); }
		public TerminalNode STRICT_EQUAL() { return getToken(JSParser.STRICT_EQUAL, 0); }
		public TerminalNode STRICT_NOT_EQUAL() { return getToken(JSParser.STRICT_NOT_EQUAL, 0); }
		public EqualityContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterEquality(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitEquality(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitEquality(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MemberAccessContext extends ExpressionContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode DOT() { return getToken(JSParser.DOT, 0); }
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public MemberAccessContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterMemberAccess(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitMemberAccess(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitMemberAccess(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OptionalIndexContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode OPTIONAL_CHAINING() { return getToken(JSParser.OPTIONAL_CHAINING, 0); }
		public TerminalNode LBRACK() { return getToken(JSParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(JSParser.RBRACK, 0); }
		public OptionalIndexContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterOptionalIndex(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitOptionalIndex(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitOptionalIndex(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public TerminalNode PLUS_ASSIGN() { return getToken(JSParser.PLUS_ASSIGN, 0); }
		public TerminalNode MINUS_ASSIGN() { return getToken(JSParser.MINUS_ASSIGN, 0); }
		public TerminalNode MULTIPLY_ASSIGN() { return getToken(JSParser.MULTIPLY_ASSIGN, 0); }
		public TerminalNode DIVIDE_ASSIGN() { return getToken(JSParser.DIVIDE_ASSIGN, 0); }
		public TerminalNode MODULO_ASSIGN() { return getToken(JSParser.MODULO_ASSIGN, 0); }
		public TerminalNode POWER_ASSIGN() { return getToken(JSParser.POWER_ASSIGN, 0); }
		public TerminalNode LSHIFT_ASSIGN() { return getToken(JSParser.LSHIFT_ASSIGN, 0); }
		public TerminalNode RSHIFT_ASSIGN() { return getToken(JSParser.RSHIFT_ASSIGN, 0); }
		public TerminalNode URSHIFT_ASSIGN() { return getToken(JSParser.URSHIFT_ASSIGN, 0); }
		public TerminalNode BITAND_ASSIGN() { return getToken(JSParser.BITAND_ASSIGN, 0); }
		public TerminalNode BITOR_ASSIGN() { return getToken(JSParser.BITOR_ASSIGN, 0); }
		public TerminalNode BITXOR_ASSIGN() { return getToken(JSParser.BITXOR_ASSIGN, 0); }
		public TerminalNode AND_ASSIGN() { return getToken(JSParser.AND_ASSIGN, 0); }
		public TerminalNode OR_ASSIGN() { return getToken(JSParser.OR_ASSIGN, 0); }
		public TerminalNode NULLISH_ASSIGN() { return getToken(JSParser.NULLISH_ASSIGN, 0); }
		public AssignmentContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterAssignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitAssignment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitAssignment(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassExprContext extends ExpressionContext {
		public ClassExpressionContext classExpression() {
			return getRuleContext(ClassExpressionContext.class,0);
		}
		public ClassExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LogicalAndContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LOGICAL_AND() { return getToken(JSParser.LOGICAL_AND, 0); }
		public LogicalAndContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterLogicalAnd(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitLogicalAnd(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitLogicalAnd(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TaggedTemplateContext extends ExpressionContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TemplateLiteralContext templateLiteral() {
			return getRuleContext(TemplateLiteralContext.class,0);
		}
		public TaggedTemplateContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterTaggedTemplate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitTaggedTemplate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitTaggedTemplate(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NullishContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode NULLISH() { return getToken(JSParser.NULLISH, 0); }
		public NullishContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterNullish(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitNullish(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitNullish(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AdditiveContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode PLUS() { return getToken(JSParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(JSParser.MINUS, 0); }
		public AdditiveContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterAdditive(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitAdditive(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitAdditive(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IndexAccessContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LBRACK() { return getToken(JSParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(JSParser.RBRACK, 0); }
		public IndexAccessContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterIndexAccess(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitIndexAccess(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitIndexAccess(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CallContext extends ExpressionContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public CallContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitCall(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BitAndContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode BITWISE_AND() { return getToken(JSParser.BITWISE_AND, 0); }
		public BitAndContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBitAnd(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBitAnd(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBitAnd(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BitXorContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode BITWISE_XOR() { return getToken(JSParser.BITWISE_XOR, 0); }
		public BitXorContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBitXor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBitXor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBitXor(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OptionalMemberContext extends ExpressionContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode OPTIONAL_CHAINING() { return getToken(JSParser.OPTIONAL_CHAINING, 0); }
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public OptionalMemberContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterOptionalMember(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitOptionalMember(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitOptionalMember(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RelationalContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LESS() { return getToken(JSParser.LESS, 0); }
		public TerminalNode GREATER() { return getToken(JSParser.GREATER, 0); }
		public TerminalNode LESS_EQUAL() { return getToken(JSParser.LESS_EQUAL, 0); }
		public TerminalNode GREATER_EQUAL() { return getToken(JSParser.GREATER_EQUAL, 0); }
		public TerminalNode INSTANCEOF() { return getToken(JSParser.INSTANCEOF, 0); }
		public TerminalNode IN() { return getToken(JSParser.IN, 0); }
		public RelationalContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterRelational(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitRelational(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitRelational(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LogicalOrContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LOGICAL_OR() { return getToken(JSParser.LOGICAL_OR, 0); }
		public LogicalOrContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterLogicalOr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitLogicalOr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitLogicalOr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TernaryContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode QUESTION() { return getToken(JSParser.QUESTION, 0); }
		public TerminalNode COLON() { return getToken(JSParser.COLON, 0); }
		public TernaryElseContext ternaryElse() {
			return getRuleContext(TernaryElseContext.class,0);
		}
		public TernaryContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterTernary(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitTernary(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitTernary(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 66;
		enterRecursionRule(_localctx, 66, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(521);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,67,_ctx) ) {
			case 1:
				{
				_localctx = new NewExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(502);
				match(NEW);
				setState(503);
				newTarget();
				setState(505);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,64,_ctx) ) {
				case 1:
					{
					setState(504);
					arguments();
					}
					break;
				}
				}
				break;
			case 2:
				{
				_localctx = new UnaryContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(507);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 584940190171136L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 566935683267L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(508);
				expression(20);
				}
				break;
			case 3:
				{
				_localctx = new ArrowContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(509);
				arrowFunction();
				}
				break;
			case 4:
				{
				_localctx = new FunctionExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(510);
				functionExpression();
				}
				break;
			case 5:
				{
				_localctx = new ClassExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(511);
				classExpression();
				}
				break;
			case 6:
				{
				_localctx = new YieldContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(512);
				match(YIELD);
				setState(518);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,66,_ctx) ) {
				case 1:
					{
					setState(513);
					if (!(!lineBreakBefore())) throw new FailedPredicateException(this, "!lineBreakBefore()");
					setState(515);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==MULTIPLY) {
						{
						setState(514);
						match(MULTIPLY);
						}
					}

					setState(517);
					expression(0);
					}
					break;
				}
				}
				break;
			case 7:
				{
				_localctx = new PrimaryExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(520);
				primary();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(597);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,69,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(595);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,68,_ctx) ) {
					case 1:
						{
						_localctx = new PowerContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(523);
						if (!(precpred(_ctx, 19))) throw new FailedPredicateException(this, "precpred(_ctx, 19)");
						setState(524);
						match(POWER);
						setState(525);
						expression(19);
						}
						break;
					case 2:
						{
						_localctx = new MultiplicativeContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(526);
						if (!(precpred(_ctx, 18))) throw new FailedPredicateException(this, "precpred(_ctx, 18)");
						setState(527);
						_la = _input.LA(1);
						if ( !(((((_la - 70)) & ~0x3f) == 0 && ((1L << (_la - 70)) & 7L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(528);
						expression(19);
						}
						break;
					case 3:
						{
						_localctx = new AdditiveContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(529);
						if (!(precpred(_ctx, 17))) throw new FailedPredicateException(this, "precpred(_ctx, 17)");
						setState(530);
						_la = _input.LA(1);
						if ( !(_la==PLUS || _la==MINUS) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(531);
						expression(18);
						}
						break;
					case 4:
						{
						_localctx = new ShiftContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(532);
						if (!(precpred(_ctx, 16))) throw new FailedPredicateException(this, "precpred(_ctx, 16)");
						setState(533);
						_la = _input.LA(1);
						if ( !(((((_la - 108)) & ~0x3f) == 0 && ((1L << (_la - 108)) & 7L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(534);
						expression(17);
						}
						break;
					case 5:
						{
						_localctx = new RelationalContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(535);
						if (!(precpred(_ctx, 15))) throw new FailedPredicateException(this, "precpred(_ctx, 15)");
						setState(536);
						_la = _input.LA(1);
						if ( !(_la==IN || _la==INSTANCEOF || ((((_la - 96)) & ~0x3f) == 0 && ((1L << (_la - 96)) & 15L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(537);
						expression(16);
						}
						break;
					case 6:
						{
						_localctx = new EqualityContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(538);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(539);
						_la = _input.LA(1);
						if ( !(((((_la - 92)) & ~0x3f) == 0 && ((1L << (_la - 92)) & 15L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(540);
						expression(15);
						}
						break;
					case 7:
						{
						_localctx = new BitAndContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(541);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(542);
						match(BITWISE_AND);
						setState(543);
						expression(14);
						}
						break;
					case 8:
						{
						_localctx = new BitXorContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(544);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(545);
						match(BITWISE_XOR);
						setState(546);
						expression(13);
						}
						break;
					case 9:
						{
						_localctx = new BitOrContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(547);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(548);
						match(BITWISE_OR);
						setState(549);
						expression(12);
						}
						break;
					case 10:
						{
						_localctx = new LogicalAndContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(550);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(551);
						match(LOGICAL_AND);
						setState(552);
						expression(11);
						}
						break;
					case 11:
						{
						_localctx = new LogicalOrContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(553);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(554);
						match(LOGICAL_OR);
						setState(555);
						expression(10);
						}
						break;
					case 12:
						{
						_localctx = new NullishContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(556);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(557);
						match(NULLISH);
						setState(558);
						expression(9);
						}
						break;
					case 13:
						{
						_localctx = new AssignmentContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(559);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(560);
						_la = _input.LA(1);
						if ( !(((((_la - 76)) & ~0x3f) == 0 && ((1L << (_la - 76)) & 65535L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(561);
						expression(6);
						}
						break;
					case 14:
						{
						_localctx = new MemberAccessContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(562);
						if (!(precpred(_ctx, 29))) throw new FailedPredicateException(this, "precpred(_ctx, 29)");
						setState(563);
						match(DOT);
						setState(564);
						propertyName();
						}
						break;
					case 15:
						{
						_localctx = new IndexAccessContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(565);
						if (!(precpred(_ctx, 28))) throw new FailedPredicateException(this, "precpred(_ctx, 28)");
						setState(566);
						match(LBRACK);
						setState(567);
						expression(0);
						setState(568);
						match(RBRACK);
						}
						break;
					case 16:
						{
						_localctx = new OptionalMemberContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(570);
						if (!(precpred(_ctx, 27))) throw new FailedPredicateException(this, "precpred(_ctx, 27)");
						setState(571);
						match(OPTIONAL_CHAINING);
						setState(572);
						propertyName();
						}
						break;
					case 17:
						{
						_localctx = new OptionalIndexContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(573);
						if (!(precpred(_ctx, 26))) throw new FailedPredicateException(this, "precpred(_ctx, 26)");
						setState(574);
						match(OPTIONAL_CHAINING);
						setState(575);
						match(LBRACK);
						setState(576);
						expression(0);
						setState(577);
						match(RBRACK);
						}
						break;
					case 18:
						{
						_localctx = new OptionalCallContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(579);
						if (!(precpred(_ctx, 25))) throw new FailedPredicateException(this, "precpred(_ctx, 25)");
						setState(580);
						match(OPTIONAL_CHAINING);
						setState(581);
						arguments();
						}
						break;
					case 19:
						{
						_localctx = new CallContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(582);
						if (!(precpred(_ctx, 23))) throw new FailedPredicateException(this, "precpred(_ctx, 23)");
						setState(583);
						arguments();
						}
						break;
					case 20:
						{
						_localctx = new TaggedTemplateContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(584);
						if (!(precpred(_ctx, 22))) throw new FailedPredicateException(this, "precpred(_ctx, 22)");
						setState(585);
						templateLiteral();
						}
						break;
					case 21:
						{
						_localctx = new PostfixContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(586);
						if (!(precpred(_ctx, 21))) throw new FailedPredicateException(this, "precpred(_ctx, 21)");
						setState(587);
						if (!(!lineBreakBefore())) throw new FailedPredicateException(this, "!lineBreakBefore()");
						setState(588);
						_la = _input.LA(1);
						if ( !(_la==INCREMENT || _la==DECREMENT) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						}
						break;
					case 22:
						{
						_localctx = new TernaryContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(589);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(590);
						match(QUESTION);
						setState(591);
						expression(0);
						setState(592);
						match(COLON);
						setState(593);
						ternaryElse();
						}
						break;
					}
					} 
				}
				setState(599);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,69,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TernaryElseContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TernaryElseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ternaryElse; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterTernaryElse(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitTernaryElse(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitTernaryElse(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TernaryElseContext ternaryElse() throws RecognitionException {
		TernaryElseContext _localctx = new TernaryElseContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_ternaryElse);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(600);
			expression(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NewTargetContext extends ParserRuleContext {
		public PrimaryContext primary() {
			return getRuleContext(PrimaryContext.class,0);
		}
		public List<TerminalNode> DOT() { return getTokens(JSParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(JSParser.DOT, i);
		}
		public List<PropertyNameContext> propertyName() {
			return getRuleContexts(PropertyNameContext.class);
		}
		public PropertyNameContext propertyName(int i) {
			return getRuleContext(PropertyNameContext.class,i);
		}
		public List<TerminalNode> LBRACK() { return getTokens(JSParser.LBRACK); }
		public TerminalNode LBRACK(int i) {
			return getToken(JSParser.LBRACK, i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> RBRACK() { return getTokens(JSParser.RBRACK); }
		public TerminalNode RBRACK(int i) {
			return getToken(JSParser.RBRACK, i);
		}
		public TerminalNode NEW() { return getToken(JSParser.NEW, 0); }
		public NewTargetContext newTarget() {
			return getRuleContext(NewTargetContext.class,0);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public NewTargetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_newTarget; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterNewTarget(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitNewTarget(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitNewTarget(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NewTargetContext newTarget() throws RecognitionException {
		NewTargetContext _localctx = new NewTargetContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_newTarget);
		try {
			int _alt;
			setState(619);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING:
			case TEMPLATE_LITERAL:
			case TEMPLATE_HEAD:
			case REGEX:
			case SUPER:
			case THIS:
			case BOOLEAN:
			case NULL:
			case BIGINT:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case LPAREN:
			case LBRACK:
			case LBRACE:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(602);
				primary();
				setState(611);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,71,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						setState(609);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case DOT:
							{
							setState(603);
							match(DOT);
							setState(604);
							propertyName();
							}
							break;
						case LBRACK:
							{
							setState(605);
							match(LBRACK);
							setState(606);
							expression(0);
							setState(607);
							match(RBRACK);
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						} 
					}
					setState(613);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,71,_ctx);
				}
				}
				break;
			case NEW:
				enterOuterAlt(_localctx, 2);
				{
				setState(614);
				match(NEW);
				setState(615);
				newTarget();
				setState(617);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,72,_ctx) ) {
				case 1:
					{
					setState(616);
					arguments();
					}
					break;
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentsContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public List<ArgumentContext> argument() {
			return getRuleContexts(ArgumentContext.class);
		}
		public ArgumentContext argument(int i) {
			return getRuleContext(ArgumentContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public ArgumentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arguments; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterArguments(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitArguments(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitArguments(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentsContext arguments() throws RecognitionException {
		ArgumentsContext _localctx = new ArgumentsContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_arguments);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(621);
			match(LPAREN);
			setState(633);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -575452877556539294L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 3062738292559580215L) != 0)) {
				{
				setState(622);
				argument();
				setState(627);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,74,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(623);
						match(COMMA);
						setState(624);
						argument();
						}
						} 
					}
					setState(629);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,74,_ctx);
				}
				setState(631);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(630);
					match(COMMA);
					}
				}

				}
			}

			setState(635);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode ELLIPSIS() { return getToken(JSParser.ELLIPSIS, 0); }
		public ArgumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterArgument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitArgument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitArgument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentContext argument() throws RecognitionException {
		ArgumentContext _localctx = new ArgumentContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_argument);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(638);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELLIPSIS) {
				{
				setState(637);
				match(ELLIPSIS);
				}
			}

			setState(640);
			expression(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode THIS() { return getToken(JSParser.THIS, 0); }
		public TerminalNode SUPER() { return getToken(JSParser.SUPER, 0); }
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public ExpressionSequenceContext expressionSequence() {
			return getRuleContext(ExpressionSequenceContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public PrimaryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primary; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterPrimary(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitPrimary(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitPrimary(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimaryContext primary() throws RecognitionException {
		PrimaryContext _localctx = new PrimaryContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_primary);
		try {
			setState(652);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(642);
				match(IDENTIFIER);
				}
				break;
			case THIS:
				enterOuterAlt(_localctx, 2);
				{
				setState(643);
				match(THIS);
				}
				break;
			case SUPER:
				enterOuterAlt(_localctx, 3);
				{
				setState(644);
				match(SUPER);
				}
				break;
			case STRING:
			case TEMPLATE_LITERAL:
			case TEMPLATE_HEAD:
			case REGEX:
			case BOOLEAN:
			case NULL:
			case BIGINT:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
				enterOuterAlt(_localctx, 4);
				{
				setState(645);
				literal();
				}
				break;
			case LBRACK:
				enterOuterAlt(_localctx, 5);
				{
				setState(646);
				arrayLiteral();
				}
				break;
			case LBRACE:
				enterOuterAlt(_localctx, 6);
				{
				setState(647);
				objectLiteral();
				}
				break;
			case LPAREN:
				enterOuterAlt(_localctx, 7);
				{
				setState(648);
				match(LPAREN);
				setState(649);
				expressionSequence();
				setState(650);
				match(RPAREN);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayLiteralContext extends ParserRuleContext {
		public TerminalNode LBRACK() { return getToken(JSParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(JSParser.RBRACK, 0); }
		public List<ArgumentContext> argument() {
			return getRuleContexts(ArgumentContext.class);
		}
		public ArgumentContext argument(int i) {
			return getRuleContext(ArgumentContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public ArrayLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterArrayLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitArrayLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitArrayLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayLiteralContext arrayLiteral() throws RecognitionException {
		ArrayLiteralContext _localctx = new ArrayLiteralContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_arrayLiteral);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(654);
			match(LBRACK);
			setState(656);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -575452877556539294L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 3062738292559580215L) != 0)) {
				{
				setState(655);
				argument();
				}
			}

			setState(664);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(658);
				match(COMMA);
				setState(660);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -575452877556539294L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 3062738292559580215L) != 0)) {
					{
					setState(659);
					argument();
					}
				}

				}
				}
				setState(666);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(667);
			match(RBRACK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectLiteralContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(JSParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(JSParser.RBRACE, 0); }
		public List<PropertyContext> property() {
			return getRuleContexts(PropertyContext.class);
		}
		public PropertyContext property(int i) {
			return getRuleContext(PropertyContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public ObjectLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterObjectLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitObjectLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitObjectLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectLiteralContext objectLiteral() throws RecognitionException {
		ObjectLiteralContext _localctx = new ObjectLiteralContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_objectLiteral);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(669);
			match(LBRACE);
			setState(681);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,84,_ctx) ) {
			case 1:
				{
				setState(670);
				property();
				setState(675);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,82,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(671);
						match(COMMA);
						setState(672);
						property();
						}
						} 
					}
					setState(677);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,82,_ctx);
				}
				setState(679);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(678);
					match(COMMA);
					}
				}

				}
				break;
			}
			setState(683);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyContext extends ParserRuleContext {
		public PropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_property; }
	 
		public PropertyContext() { }
		public void copyFrom(PropertyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodContext extends PropertyContext {
		public PropertyKeyContext propertyKey() {
			return getRuleContext(PropertyKeyContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public TerminalNode MULTIPLY() { return getToken(JSParser.MULTIPLY, 0); }
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public MethodContext(PropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitMethod(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitMethod(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class KeyValueContext extends PropertyContext {
		public PropertyKeyContext propertyKey() {
			return getRuleContext(PropertyKeyContext.class,0);
		}
		public TerminalNode COLON() { return getToken(JSParser.COLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public KeyValueContext(PropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterKeyValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitKeyValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitKeyValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class GetterSetterContext extends PropertyContext {
		public AccessorContext accessor() {
			return getRuleContext(AccessorContext.class,0);
		}
		public PropertyKeyContext propertyKey() {
			return getRuleContext(PropertyKeyContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(JSParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JSParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public GetterSetterContext(PropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterGetterSetter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitGetterSetter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitGetterSetter(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ShorthandContext extends PropertyContext {
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ShorthandContext(PropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterShorthand(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitShorthand(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitShorthand(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SpreadContext extends PropertyContext {
		public TerminalNode ELLIPSIS() { return getToken(JSParser.ELLIPSIS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public SpreadContext(PropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterSpread(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitSpread(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitSpread(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyContext property() throws RecognitionException {
		PropertyContext _localctx = new PropertyContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_property);
		int _la;
		try {
			setState(719);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,90,_ctx) ) {
			case 1:
				_localctx = new KeyValueContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(685);
				propertyKey();
				setState(686);
				match(COLON);
				setState(687);
				expression(0);
				}
				break;
			case 2:
				_localctx = new MethodContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(690);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,85,_ctx) ) {
				case 1:
					{
					setState(689);
					match(ASYNC);
					}
					break;
				}
				setState(693);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==MULTIPLY) {
					{
					setState(692);
					match(MULTIPLY);
					}
				}

				setState(695);
				propertyKey();
				setState(696);
				match(LPAREN);
				setState(698);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 112)) & ~0x3f) == 0 && ((1L << (_la - 112)) & 10753L) != 0)) {
					{
					setState(697);
					parameters();
					}
				}

				setState(700);
				match(RPAREN);
				setState(701);
				block();
				}
				break;
			case 3:
				_localctx = new GetterSetterContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(703);
				accessor();
				setState(704);
				propertyKey();
				setState(705);
				match(LPAREN);
				setState(707);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 112)) & ~0x3f) == 0 && ((1L << (_la - 112)) & 10753L) != 0)) {
					{
					setState(706);
					parameters();
					}
				}

				setState(709);
				match(RPAREN);
				setState(710);
				block();
				}
				break;
			case 4:
				_localctx = new ShorthandContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(712);
				match(IDENTIFIER);
				setState(715);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ASSIGN) {
					{
					setState(713);
					match(ASSIGN);
					setState(714);
					expression(0);
					}
				}

				}
				break;
			case 5:
				_localctx = new SpreadContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(717);
				match(ELLIPSIS);
				setState(718);
				expression(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyKeyContext extends ParserRuleContext {
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode STRING() { return getToken(JSParser.STRING, 0); }
		public TerminalNode INTEGER() { return getToken(JSParser.INTEGER, 0); }
		public TerminalNode FLOAT() { return getToken(JSParser.FLOAT, 0); }
		public TerminalNode LBRACK() { return getToken(JSParser.LBRACK, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RBRACK() { return getToken(JSParser.RBRACK, 0); }
		public PropertyKeyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyKey; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterPropertyKey(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitPropertyKey(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitPropertyKey(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyKeyContext propertyKey() throws RecognitionException {
		PropertyKeyContext _localctx = new PropertyKeyContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_propertyKey);
		try {
			setState(729);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case BREAK:
			case CASE:
			case CATCH:
			case CLASS:
			case CONST:
			case CONTINUE:
			case DEFAULT:
			case DELETE:
			case DO:
			case ELSE:
			case EXPORT:
			case EXTENDS:
			case FINALLY:
			case FOR:
			case FUNCTION:
			case IF:
			case IMPORT:
			case IN:
			case INSTANCEOF:
			case LET:
			case NEW:
			case RETURN:
			case SUPER:
			case SWITCH:
			case THIS:
			case THROW:
			case TRY:
			case TYPEOF:
			case VAR:
			case VOID:
			case WHILE:
			case WITH:
			case YIELD:
			case ASYNC:
			case AWAIT:
			case DEBUGGER:
			case ENUM:
			case STATIC:
			case IMPLEMENTS:
			case INTERFACE:
			case PACKAGE:
			case PRIVATE:
			case PROTECTED:
			case PUBLIC:
			case BOOLEAN:
			case NULL:
			case IDENTIFIER:
			case PRIVATE_IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(721);
				propertyName();
				}
				break;
			case STRING:
				enterOuterAlt(_localctx, 2);
				{
				setState(722);
				match(STRING);
				}
				break;
			case INTEGER:
				enterOuterAlt(_localctx, 3);
				{
				setState(723);
				match(INTEGER);
				}
				break;
			case FLOAT:
				enterOuterAlt(_localctx, 4);
				{
				setState(724);
				match(FLOAT);
				}
				break;
			case LBRACK:
				enterOuterAlt(_localctx, 5);
				{
				setState(725);
				match(LBRACK);
				setState(726);
				expression(0);
				setState(727);
				match(RBRACK);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AccessorContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public AccessorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_accessor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterAccessor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitAccessor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitAccessor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AccessorContext accessor() throws RecognitionException {
		AccessorContext _localctx = new AccessorContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_accessor);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(731);
			if (!(_input.LT(1).getText().equals("get") || _input.LT(1).getText().equals("set"))) throw new FailedPredicateException(this, "_input.LT(1).getText().equals(\"get\") || _input.LT(1).getText().equals(\"set\")");
			setState(732);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyNameContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(JSParser.PRIVATE_IDENTIFIER, 0); }
		public TerminalNode BOOLEAN() { return getToken(JSParser.BOOLEAN, 0); }
		public TerminalNode NULL() { return getToken(JSParser.NULL, 0); }
		public TerminalNode BREAK() { return getToken(JSParser.BREAK, 0); }
		public TerminalNode CASE() { return getToken(JSParser.CASE, 0); }
		public TerminalNode CATCH() { return getToken(JSParser.CATCH, 0); }
		public TerminalNode CLASS() { return getToken(JSParser.CLASS, 0); }
		public TerminalNode CONST() { return getToken(JSParser.CONST, 0); }
		public TerminalNode CONTINUE() { return getToken(JSParser.CONTINUE, 0); }
		public TerminalNode DEFAULT() { return getToken(JSParser.DEFAULT, 0); }
		public TerminalNode DELETE() { return getToken(JSParser.DELETE, 0); }
		public TerminalNode DO() { return getToken(JSParser.DO, 0); }
		public TerminalNode ELSE() { return getToken(JSParser.ELSE, 0); }
		public TerminalNode EXPORT() { return getToken(JSParser.EXPORT, 0); }
		public TerminalNode EXTENDS() { return getToken(JSParser.EXTENDS, 0); }
		public TerminalNode FINALLY() { return getToken(JSParser.FINALLY, 0); }
		public TerminalNode FOR() { return getToken(JSParser.FOR, 0); }
		public TerminalNode FUNCTION() { return getToken(JSParser.FUNCTION, 0); }
		public TerminalNode IF() { return getToken(JSParser.IF, 0); }
		public TerminalNode IMPORT() { return getToken(JSParser.IMPORT, 0); }
		public TerminalNode IN() { return getToken(JSParser.IN, 0); }
		public TerminalNode INSTANCEOF() { return getToken(JSParser.INSTANCEOF, 0); }
		public TerminalNode LET() { return getToken(JSParser.LET, 0); }
		public TerminalNode NEW() { return getToken(JSParser.NEW, 0); }
		public TerminalNode RETURN() { return getToken(JSParser.RETURN, 0); }
		public TerminalNode SUPER() { return getToken(JSParser.SUPER, 0); }
		public TerminalNode SWITCH() { return getToken(JSParser.SWITCH, 0); }
		public TerminalNode THIS() { return getToken(JSParser.THIS, 0); }
		public TerminalNode THROW() { return getToken(JSParser.THROW, 0); }
		public TerminalNode TRY() { return getToken(JSParser.TRY, 0); }
		public TerminalNode TYPEOF() { return getToken(JSParser.TYPEOF, 0); }
		public TerminalNode VAR() { return getToken(JSParser.VAR, 0); }
		public TerminalNode VOID() { return getToken(JSParser.VOID, 0); }
		public TerminalNode WHILE() { return getToken(JSParser.WHILE, 0); }
		public TerminalNode WITH() { return getToken(JSParser.WITH, 0); }
		public TerminalNode YIELD() { return getToken(JSParser.YIELD, 0); }
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public TerminalNode AWAIT() { return getToken(JSParser.AWAIT, 0); }
		public TerminalNode DEBUGGER() { return getToken(JSParser.DEBUGGER, 0); }
		public TerminalNode ENUM() { return getToken(JSParser.ENUM, 0); }
		public TerminalNode STATIC() { return getToken(JSParser.STATIC, 0); }
		public TerminalNode IMPLEMENTS() { return getToken(JSParser.IMPLEMENTS, 0); }
		public TerminalNode INTERFACE() { return getToken(JSParser.INTERFACE, 0); }
		public TerminalNode PACKAGE() { return getToken(JSParser.PACKAGE, 0); }
		public TerminalNode PRIVATE() { return getToken(JSParser.PRIVATE, 0); }
		public TerminalNode PROTECTED() { return getToken(JSParser.PROTECTED, 0); }
		public TerminalNode PUBLIC() { return getToken(JSParser.PUBLIC, 0); }
		public PropertyNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterPropertyName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitPropertyName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitPropertyName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyNameContext propertyName() throws RecognitionException {
		PropertyNameContext _localctx = new PropertyNameContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_propertyName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(734);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2305843009213661184L) != 0) || _la==IDENTIFIER || _la==PRIVATE_IDENTIFIER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralContext extends ParserRuleContext {
		public TerminalNode INTEGER() { return getToken(JSParser.INTEGER, 0); }
		public TerminalNode FLOAT() { return getToken(JSParser.FLOAT, 0); }
		public TerminalNode HEX_NUMBER() { return getToken(JSParser.HEX_NUMBER, 0); }
		public TerminalNode OCTAL_NUMBER() { return getToken(JSParser.OCTAL_NUMBER, 0); }
		public TerminalNode BINARY_NUMBER() { return getToken(JSParser.BINARY_NUMBER, 0); }
		public TerminalNode BIGINT() { return getToken(JSParser.BIGINT, 0); }
		public TerminalNode STRING() { return getToken(JSParser.STRING, 0); }
		public TerminalNode BOOLEAN() { return getToken(JSParser.BOOLEAN, 0); }
		public TerminalNode NULL() { return getToken(JSParser.NULL, 0); }
		public TerminalNode REGEX() { return getToken(JSParser.REGEX, 0); }
		public TemplateLiteralContext templateLiteral() {
			return getRuleContext(TemplateLiteralContext.class,0);
		}
		public LiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralContext literal() throws RecognitionException {
		LiteralContext _localctx = new LiteralContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_literal);
		try {
			setState(747);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INTEGER:
				enterOuterAlt(_localctx, 1);
				{
				setState(736);
				match(INTEGER);
				}
				break;
			case FLOAT:
				enterOuterAlt(_localctx, 2);
				{
				setState(737);
				match(FLOAT);
				}
				break;
			case HEX_NUMBER:
				enterOuterAlt(_localctx, 3);
				{
				setState(738);
				match(HEX_NUMBER);
				}
				break;
			case OCTAL_NUMBER:
				enterOuterAlt(_localctx, 4);
				{
				setState(739);
				match(OCTAL_NUMBER);
				}
				break;
			case BINARY_NUMBER:
				enterOuterAlt(_localctx, 5);
				{
				setState(740);
				match(BINARY_NUMBER);
				}
				break;
			case BIGINT:
				enterOuterAlt(_localctx, 6);
				{
				setState(741);
				match(BIGINT);
				}
				break;
			case STRING:
				enterOuterAlt(_localctx, 7);
				{
				setState(742);
				match(STRING);
				}
				break;
			case BOOLEAN:
				enterOuterAlt(_localctx, 8);
				{
				setState(743);
				match(BOOLEAN);
				}
				break;
			case NULL:
				enterOuterAlt(_localctx, 9);
				{
				setState(744);
				match(NULL);
				}
				break;
			case REGEX:
				enterOuterAlt(_localctx, 10);
				{
				setState(745);
				match(REGEX);
				}
				break;
			case TEMPLATE_LITERAL:
			case TEMPLATE_HEAD:
				enterOuterAlt(_localctx, 11);
				{
				setState(746);
				templateLiteral();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateLiteralContext extends ParserRuleContext {
		public TerminalNode TEMPLATE_LITERAL() { return getToken(JSParser.TEMPLATE_LITERAL, 0); }
		public TerminalNode TEMPLATE_HEAD() { return getToken(JSParser.TEMPLATE_HEAD, 0); }
		public List<ExpressionSequenceContext> expressionSequence() {
			return getRuleContexts(ExpressionSequenceContext.class);
		}
		public ExpressionSequenceContext expressionSequence(int i) {
			return getRuleContext(ExpressionSequenceContext.class,i);
		}
		public TerminalNode TEMPLATE_TAIL() { return getToken(JSParser.TEMPLATE_TAIL, 0); }
		public List<TerminalNode> TEMPLATE_MIDDLE() { return getTokens(JSParser.TEMPLATE_MIDDLE); }
		public TerminalNode TEMPLATE_MIDDLE(int i) {
			return getToken(JSParser.TEMPLATE_MIDDLE, i);
		}
		public TemplateLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templateLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterTemplateLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitTemplateLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitTemplateLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateLiteralContext templateLiteral() throws RecognitionException {
		TemplateLiteralContext _localctx = new TemplateLiteralContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_templateLiteral);
		int _la;
		try {
			setState(761);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TEMPLATE_LITERAL:
				enterOuterAlt(_localctx, 1);
				{
				setState(749);
				match(TEMPLATE_LITERAL);
				}
				break;
			case TEMPLATE_HEAD:
				enterOuterAlt(_localctx, 2);
				{
				setState(750);
				match(TEMPLATE_HEAD);
				setState(751);
				expressionSequence();
				setState(756);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==TEMPLATE_MIDDLE) {
					{
					{
					setState(752);
					match(TEMPLATE_MIDDLE);
					setState(753);
					expressionSequence();
					}
					}
					setState(758);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(759);
				match(TEMPLATE_TAIL);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 1:
			return statement_sempred((StatementContext)_localctx, predIndex);
		case 3:
			return eos_sempred((EosContext)_localctx, predIndex);
		case 10:
			return jumpStatement_sempred((JumpStatementContext)_localctx, predIndex);
		case 32:
			return of_sempred((OfContext)_localctx, predIndex);
		case 33:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		case 43:
			return accessor_sempred((AccessorContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean statement_sempred(StatementContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return _input.LT(1).getType() != LBRACE && _input.LT(1).getType() != FUNCTION && _input.LT(1).getType() != CLASS;
		}
		return true;
	}
	private boolean eos_sempred(EosContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return _input.LT(1).getType() == RBRACE;
		case 2:
			return _input.LT(1).getType() == EOF;
		case 3:
			return lineBreakBefore();
		}
		return true;
	}
	private boolean jumpStatement_sempred(JumpStatementContext _localctx, int predIndex) {
		switch (predIndex) {
		case 4:
			return !lineBreakBefore();
		case 5:
			return !lineBreakBefore();
		case 6:
			return !lineBreakBefore();
		}
		return true;
	}
	private boolean of_sempred(OfContext _localctx, int predIndex) {
		switch (predIndex) {
		case 7:
			return _input.LT(1).getText().equals("of");
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 8:
			return !lineBreakBefore();
		case 9:
			return precpred(_ctx, 19);
		case 10:
			return precpred(_ctx, 18);
		case 11:
			return precpred(_ctx, 17);
		case 12:
			return precpred(_ctx, 16);
		case 13:
			return precpred(_ctx, 15);
		case 14:
			return precpred(_ctx, 14);
		case 15:
			return precpred(_ctx, 13);
		case 16:
			return precpred(_ctx, 12);
		case 17:
			return precpred(_ctx, 11);
		case 18:
			return precpred(_ctx, 10);
		case 19:
			return precpred(_ctx, 9);
		case 20:
			return precpred(_ctx, 8);
		case 21:
			return precpred(_ctx, 6);
		case 22:
			return precpred(_ctx, 29);
		case 23:
			return precpred(_ctx, 28);
		case 24:
			return precpred(_ctx, 27);
		case 25:
			return precpred(_ctx, 26);
		case 26:
			return precpred(_ctx, 25);
		case 27:
			return precpred(_ctx, 23);
		case 28:
			return precpred(_ctx, 22);
		case 29:
			return precpred(_ctx, 21);
		case 30:
			return !lineBreakBefore();
		case 31:
			return precpred(_ctx, 7);
		}
		return true;
	}
	private boolean accessor_sempred(AccessorContext _localctx, int predIndex) {
		switch (predIndex) {
		case 32:
			return _input.LT(1).getText().equals("get") || _input.LT(1).getText().equals("set");
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0094\u02fc\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007"+
		"\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007"+
		"\u0015\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007"+
		"\u0018\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007"+
		"\u001b\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007"+
		"\u001e\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007"+
		"\"\u0002#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007"+
		"\'\u0002(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007"+
		",\u0002-\u0007-\u0002.\u0007.\u0001\u0000\u0005\u0000`\b\u0000\n\u0000"+
		"\f\u0000c\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0003\u0001x\b\u0001\u0001\u0002\u0001"+
		"\u0002\u0005\u0002|\b\u0002\n\u0002\f\u0002\u007f\t\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003"+
		"\u0087\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004\u008c\b"+
		"\u0004\n\u0004\f\u0004\u008f\t\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u0098\b\u0005"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u009e\b\u0006"+
		"\n\u0006\f\u0006\u00a1\t\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0005\u0006\u00a7\b\u0006\n\u0006\f\u0006\u00aa\t\u0006\u0003\u0006"+
		"\u00ac\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u00b1\b"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u00b7"+
		"\b\u0007\u0001\b\u0001\b\u0003\b\u00bb\b\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\t\u0001\t\u0003\t\u00c2\b\t\u0001\n\u0001\n\u0001\n\u0003\n\u00c7\b\n"+
		"\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u00cd\b\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0003\n\u00d3\b\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003"+
		"\n\u00da\b\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0005\f\u00e6\b\f\n\f\f\f\u00e9\t\f"+
		"\u0001\f\u0001\f\u0005\f\u00ed\b\f\n\f\f\f\u00f0\t\f\u0003\f\u00f2\b\f"+
		"\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\r\u0005\r\u00fa\b\r\n\r"+
		"\f\r\u00fd\t\r\u0001\u000e\u0001\u000e\u0001\u000e\u0005\u000e\u0102\b"+
		"\u000e\n\u000e\f\u000e\u0105\t\u000e\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0003\u000f\u010b\b\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0003\u000f\u0111\b\u000f\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0003\u0010\u0117\b\u0010\u0001\u0010\u0001\u0010\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0012\u0003\u0012\u011f\b\u0012\u0001\u0012"+
		"\u0001\u0012\u0003\u0012\u0123\b\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0003\u0012\u0128\b\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013"+
		"\u0003\u0013\u012e\b\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u0132\b"+
		"\u0013\u0001\u0013\u0003\u0013\u0135\b\u0013\u0001\u0013\u0001\u0013\u0003"+
		"\u0013\u0139\b\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0003\u0014\u0142\b\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0015\u0001\u0015\u0003\u0015\u0148\b\u0015\u0001\u0015\u0001"+
		"\u0015\u0003\u0015\u014c\b\u0015\u0001\u0015\u0001\u0015\u0001\u0016\u0001"+
		"\u0016\u0005\u0016\u0152\b\u0016\n\u0016\f\u0016\u0155\t\u0016\u0001\u0016"+
		"\u0001\u0016\u0001\u0017\u0003\u0017\u015a\b\u0017\u0001\u0017\u0001\u0017"+
		"\u0001\u0017\u0001\u0017\u0003\u0017\u0160\b\u0017\u0001\u0017\u0001\u0017"+
		"\u0001\u0017\u0001\u0017\u0003\u0017\u0166\b\u0017\u0001\u0017\u0003\u0017"+
		"\u0169\b\u0017\u0001\u0017\u0003\u0017\u016c\b\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0003\u0017\u0171\b\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0003\u0017\u0177\b\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0003\u0017\u017c\b\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0003\u0017\u0183\b\u0017\u0001\u0018\u0001\u0018\u0003"+
		"\u0018\u0187\b\u0018\u0001\u0019\u0003\u0019\u018a\b\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0003\u0019\u018f\b\u0019\u0001\u0019\u0003\u0019"+
		"\u0192\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u0197\b"+
		"\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0005\u001a\u019c\b\u001a\n"+
		"\u001a\f\u001a\u019f\t\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0003"+
		"\u001a\u01a4\b\u001a\u0001\u001a\u0003\u001a\u01a7\b\u001a\u0001\u001b"+
		"\u0001\u001b\u0003\u001b\u01ab\b\u001b\u0001\u001b\u0001\u001b\u0003\u001b"+
		"\u01af\b\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001d\u0001\u001d"+
		"\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d"+
		"\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0003\u001d"+
		"\u01c1\b\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u01c6\b"+
		"\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u01ca\b\u001d\u0001\u001d\u0001"+
		"\u001d\u0003\u001d\u01ce\b\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u01dc\b\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0003"+
		"\u001d\u01e5\b\u001d\u0001\u001e\u0001\u001e\u0003\u001e\u01e9\b\u001e"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0003\u001f\u01ee\b\u001f\u0001\u001f"+
		"\u0003\u001f\u01f1\b\u001f\u0001 \u0001 \u0001 \u0001!\u0001!\u0001!\u0001"+
		"!\u0003!\u01fa\b!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001"+
		"!\u0003!\u0204\b!\u0001!\u0003!\u0207\b!\u0001!\u0003!\u020a\b!\u0001"+
		"!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001"+
		"!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001"+
		"!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001"+
		"!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001"+
		"!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001"+
		"!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001"+
		"!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001"+
		"!\u0001!\u0005!\u0254\b!\n!\f!\u0257\t!\u0001\"\u0001\"\u0001#\u0001#"+
		"\u0001#\u0001#\u0001#\u0001#\u0001#\u0005#\u0262\b#\n#\f#\u0265\t#\u0001"+
		"#\u0001#\u0001#\u0003#\u026a\b#\u0003#\u026c\b#\u0001$\u0001$\u0001$\u0001"+
		"$\u0005$\u0272\b$\n$\f$\u0275\t$\u0001$\u0003$\u0278\b$\u0003$\u027a\b"+
		"$\u0001$\u0001$\u0001%\u0003%\u027f\b%\u0001%\u0001%\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0003&\u028d\b&\u0001"+
		"\'\u0001\'\u0003\'\u0291\b\'\u0001\'\u0001\'\u0003\'\u0295\b\'\u0005\'"+
		"\u0297\b\'\n\'\f\'\u029a\t\'\u0001\'\u0001\'\u0001(\u0001(\u0001(\u0001"+
		"(\u0005(\u02a2\b(\n(\f(\u02a5\t(\u0001(\u0003(\u02a8\b(\u0003(\u02aa\b"+
		"(\u0001(\u0001(\u0001)\u0001)\u0001)\u0001)\u0001)\u0003)\u02b3\b)\u0001"+
		")\u0003)\u02b6\b)\u0001)\u0001)\u0001)\u0003)\u02bb\b)\u0001)\u0001)\u0001"+
		")\u0001)\u0001)\u0001)\u0001)\u0003)\u02c4\b)\u0001)\u0001)\u0001)\u0001"+
		")\u0001)\u0001)\u0003)\u02cc\b)\u0001)\u0001)\u0003)\u02d0\b)\u0001*\u0001"+
		"*\u0001*\u0001*\u0001*\u0001*\u0001*\u0001*\u0003*\u02da\b*\u0001+\u0001"+
		"+\u0001+\u0001,\u0001,\u0001-\u0001-\u0001-\u0001-\u0001-\u0001-\u0001"+
		"-\u0001-\u0001-\u0001-\u0001-\u0003-\u02ec\b-\u0001.\u0001.\u0001.\u0001"+
		".\u0001.\u0005.\u02f3\b.\n.\f.\u02f6\t.\u0001.\u0001.\u0003.\u02fa\b."+
		"\u0001.\u0000\u0001B/\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012"+
		"\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\"+
		"\u0000\u000b\u0002\u0000\"\"++\u0003\u0000\u0013\u0013\"\"++\b\u0000\u0016"+
		"\u0016**,,11DEJKffkk\u0001\u0000FH\u0001\u0000DE\u0001\u0000ln\u0002\u0000"+
		" !`c\u0001\u0000\\_\u0001\u0000L[\u0001\u0000JK\u0002\u0000\u000f<}~\u036d"+
		"\u0000a\u0001\u0000\u0000\u0000\u0002w\u0001\u0000\u0000\u0000\u0004y"+
		"\u0001\u0000\u0000\u0000\u0006\u0086\u0001\u0000\u0000\u0000\b\u0088\u0001"+
		"\u0000\u0000\u0000\n\u0090\u0001\u0000\u0000\u0000\f\u00ab\u0001\u0000"+
		"\u0000\u0000\u000e\u00b6\u0001\u0000\u0000\u0000\u0010\u00ba\u0001\u0000"+
		"\u0000\u0000\u0012\u00c1\u0001\u0000\u0000\u0000\u0014\u00d9\u0001\u0000"+
		"\u0000\u0000\u0016\u00db\u0001\u0000\u0000\u0000\u0018\u00df\u0001\u0000"+
		"\u0000\u0000\u001a\u00f5\u0001\u0000\u0000\u0000\u001c\u00fe\u0001\u0000"+
		"\u0000\u0000\u001e\u0110\u0001\u0000\u0000\u0000 \u0112\u0001\u0000\u0000"+
		"\u0000\"\u011a\u0001\u0000\u0000\u0000$\u011e\u0001\u0000\u0000\u0000"+
		"&\u012d\u0001\u0000\u0000\u0000(\u013d\u0001\u0000\u0000\u0000*\u0145"+
		"\u0001\u0000\u0000\u0000,\u014f\u0001\u0000\u0000\u0000.\u0182\u0001\u0000"+
		"\u0000\u00000\u0186\u0001\u0000\u0000\u00002\u0189\u0001\u0000\u0000\u0000"+
		"4\u01a6\u0001\u0000\u0000\u00006\u01aa\u0001\u0000\u0000\u00008\u01b0"+
		"\u0001\u0000\u0000\u0000:\u01e4\u0001\u0000\u0000\u0000<\u01e8\u0001\u0000"+
		"\u0000\u0000>\u01f0\u0001\u0000\u0000\u0000@\u01f2\u0001\u0000\u0000\u0000"+
		"B\u0209\u0001\u0000\u0000\u0000D\u0258\u0001\u0000\u0000\u0000F\u026b"+
		"\u0001\u0000\u0000\u0000H\u026d\u0001\u0000\u0000\u0000J\u027e\u0001\u0000"+
		"\u0000\u0000L\u028c\u0001\u0000\u0000\u0000N\u028e\u0001\u0000\u0000\u0000"+
		"P\u029d\u0001\u0000\u0000\u0000R\u02cf\u0001\u0000\u0000\u0000T\u02d9"+
		"\u0001\u0000\u0000\u0000V\u02db\u0001\u0000\u0000\u0000X\u02de\u0001\u0000"+
		"\u0000\u0000Z\u02eb\u0001\u0000\u0000\u0000\\\u02f9\u0001\u0000\u0000"+
		"\u0000^`\u0003\u0002\u0001\u0000_^\u0001\u0000\u0000\u0000`c\u0001\u0000"+
		"\u0000\u0000a_\u0001\u0000\u0000\u0000ab\u0001\u0000\u0000\u0000bd\u0001"+
		"\u0000\u0000\u0000ca\u0001\u0000\u0000\u0000de\u0005\u0000\u0000\u0001"+
		"e\u0001\u0001\u0000\u0000\u0000fx\u0003\u0004\u0002\u0000gx\u0003$\u0012"+
		"\u0000hx\u0003(\u0014\u0000ij\u0003\f\u0006\u0000jk\u0003\u0006\u0003"+
		"\u0000kx\u0001\u0000\u0000\u0000lx\u0003\n\u0005\u0000mx\u0003:\u001d"+
		"\u0000nx\u0003\u0014\n\u0000ox\u0003\u0016\u000b\u0000px\u0003\u0018\f"+
		"\u0000qx\u0003\u001e\u000f\u0000rs\u0004\u0001\u0000\u0000st\u0003\b\u0004"+
		"\u0000tu\u0003\u0006\u0003\u0000ux\u0001\u0000\u0000\u0000vx\u0005v\u0000"+
		"\u0000wf\u0001\u0000\u0000\u0000wg\u0001\u0000\u0000\u0000wh\u0001\u0000"+
		"\u0000\u0000wi\u0001\u0000\u0000\u0000wl\u0001\u0000\u0000\u0000wm\u0001"+
		"\u0000\u0000\u0000wn\u0001\u0000\u0000\u0000wo\u0001\u0000\u0000\u0000"+
		"wp\u0001\u0000\u0000\u0000wq\u0001\u0000\u0000\u0000wr\u0001\u0000\u0000"+
		"\u0000wv\u0001\u0000\u0000\u0000x\u0003\u0001\u0000\u0000\u0000y}\u0005"+
		"{\u0000\u0000z|\u0003\u0002\u0001\u0000{z\u0001\u0000\u0000\u0000|\u007f"+
		"\u0001\u0000\u0000\u0000}{\u0001\u0000\u0000\u0000}~\u0001\u0000\u0000"+
		"\u0000~\u0080\u0001\u0000\u0000\u0000\u007f}\u0001\u0000\u0000\u0000\u0080"+
		"\u0081\u0005|\u0000\u0000\u0081\u0005\u0001\u0000\u0000\u0000\u0082\u0087"+
		"\u0005v\u0000\u0000\u0083\u0087\u0004\u0003\u0001\u0000\u0084\u0087\u0004"+
		"\u0003\u0002\u0000\u0085\u0087\u0004\u0003\u0003\u0000\u0086\u0082\u0001"+
		"\u0000\u0000\u0000\u0086\u0083\u0001\u0000\u0000\u0000\u0086\u0084\u0001"+
		"\u0000\u0000\u0000\u0086\u0085\u0001\u0000\u0000\u0000\u0087\u0007\u0001"+
		"\u0000\u0000\u0000\u0088\u008d\u0003B!\u0000\u0089\u008a\u0005u\u0000"+
		"\u0000\u008a\u008c\u0003B!\u0000\u008b\u0089\u0001\u0000\u0000\u0000\u008c"+
		"\u008f\u0001\u0000\u0000\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008d"+
		"\u008e\u0001\u0000\u0000\u0000\u008e\t\u0001\u0000\u0000\u0000\u008f\u008d"+
		"\u0001\u0000\u0000\u0000\u0090\u0091\u0005\u001e\u0000\u0000\u0091\u0092"+
		"\u0005w\u0000\u0000\u0092\u0093\u0003\b\u0004\u0000\u0093\u0094\u0005"+
		"x\u0000\u0000\u0094\u0097\u0003\u0002\u0001\u0000\u0095\u0096\u0005\u0018"+
		"\u0000\u0000\u0096\u0098\u0003\u0002\u0001\u0000\u0097\u0095\u0001\u0000"+
		"\u0000\u0000\u0097\u0098\u0001\u0000\u0000\u0000\u0098\u000b\u0001\u0000"+
		"\u0000\u0000\u0099\u009a\u0007\u0000\u0000\u0000\u009a\u009f\u0003\u000e"+
		"\u0007\u0000\u009b\u009c\u0005u\u0000\u0000\u009c\u009e\u0003\u000e\u0007"+
		"\u0000\u009d\u009b\u0001\u0000\u0000\u0000\u009e\u00a1\u0001\u0000\u0000"+
		"\u0000\u009f\u009d\u0001\u0000\u0000\u0000\u009f\u00a0\u0001\u0000\u0000"+
		"\u0000\u00a0\u00ac\u0001\u0000\u0000\u0000\u00a1\u009f\u0001\u0000\u0000"+
		"\u0000\u00a2\u00a3\u0005\u0013\u0000\u0000\u00a3\u00a8\u0003\u0010\b\u0000"+
		"\u00a4\u00a5\u0005u\u0000\u0000\u00a5\u00a7\u0003\u0010\b\u0000\u00a6"+
		"\u00a4\u0001\u0000\u0000\u0000\u00a7\u00aa\u0001\u0000\u0000\u0000\u00a8"+
		"\u00a6\u0001\u0000\u0000\u0000\u00a8\u00a9\u0001\u0000\u0000\u0000\u00a9"+
		"\u00ac\u0001\u0000\u0000\u0000\u00aa\u00a8\u0001\u0000\u0000\u0000\u00ab"+
		"\u0099\u0001\u0000\u0000\u0000\u00ab\u00a2\u0001\u0000\u0000\u0000\u00ac"+
		"\r\u0001\u0000\u0000\u0000\u00ad\u00b0\u0005}\u0000\u0000\u00ae\u00af"+
		"\u0005L\u0000\u0000\u00af\u00b1\u0003B!\u0000\u00b0\u00ae\u0001\u0000"+
		"\u0000\u0000\u00b0\u00b1\u0001\u0000\u0000\u0000\u00b1\u00b7\u0001\u0000"+
		"\u0000\u0000\u00b2\u00b3\u0003\u0012\t\u0000\u00b3\u00b4\u0005L\u0000"+
		"\u0000\u00b4\u00b5\u0003B!\u0000\u00b5\u00b7\u0001\u0000\u0000\u0000\u00b6"+
		"\u00ad\u0001\u0000\u0000\u0000\u00b6\u00b2\u0001\u0000\u0000\u0000\u00b7"+
		"\u000f\u0001\u0000\u0000\u0000\u00b8\u00bb\u0005}\u0000\u0000\u00b9\u00bb"+
		"\u0003\u0012\t\u0000\u00ba\u00b8\u0001\u0000\u0000\u0000\u00ba\u00b9\u0001"+
		"\u0000\u0000\u0000\u00bb\u00bc\u0001\u0000\u0000\u0000\u00bc\u00bd\u0005"+
		"L\u0000\u0000\u00bd\u00be\u0003B!\u0000\u00be\u0011\u0001\u0000\u0000"+
		"\u0000\u00bf\u00c2\u0003N\'\u0000\u00c0\u00c2\u0003P(\u0000\u00c1\u00bf"+
		"\u0001\u0000\u0000\u0000\u00c1\u00c0\u0001\u0000\u0000\u0000\u00c2\u0013"+
		"\u0001\u0000\u0000\u0000\u00c3\u00c6\u0005$\u0000\u0000\u00c4\u00c5\u0004"+
		"\n\u0004\u0000\u00c5\u00c7\u0003\b\u0004\u0000\u00c6\u00c4\u0001\u0000"+
		"\u0000\u0000\u00c6\u00c7\u0001\u0000\u0000\u0000\u00c7\u00c8\u0001\u0000"+
		"\u0000\u0000\u00c8\u00da\u0003\u0006\u0003\u0000\u00c9\u00cc\u0005\u000f"+
		"\u0000\u0000\u00ca\u00cb\u0004\n\u0005\u0000\u00cb\u00cd\u0005}\u0000"+
		"\u0000\u00cc\u00ca\u0001\u0000\u0000\u0000\u00cc\u00cd\u0001\u0000\u0000"+
		"\u0000\u00cd\u00ce\u0001\u0000\u0000\u0000\u00ce\u00da\u0003\u0006\u0003"+
		"\u0000\u00cf\u00d2\u0005\u0014\u0000\u0000\u00d0\u00d1\u0004\n\u0006\u0000"+
		"\u00d1\u00d3\u0005}\u0000\u0000\u00d2\u00d0\u0001\u0000\u0000\u0000\u00d2"+
		"\u00d3\u0001\u0000\u0000\u0000\u00d3\u00d4\u0001\u0000\u0000\u0000\u00d4"+
		"\u00da\u0003\u0006\u0003\u0000\u00d5\u00d6\u0005(\u0000\u0000\u00d6\u00d7"+
		"\u0003\b\u0004\u0000\u00d7\u00d8\u0003\u0006\u0003\u0000\u00d8\u00da\u0001"+
		"\u0000\u0000\u0000\u00d9\u00c3\u0001\u0000\u0000\u0000\u00d9\u00c9\u0001"+
		"\u0000\u0000\u0000\u00d9\u00cf\u0001\u0000\u0000\u0000\u00d9\u00d5\u0001"+
		"\u0000\u0000\u0000\u00da\u0015\u0001\u0000\u0000\u0000\u00db\u00dc\u0005"+
		"}\u0000\u0000\u00dc\u00dd\u0005s\u0000\u0000\u00dd\u00de\u0003\u0002\u0001"+
		"\u0000\u00de\u0017\u0001\u0000\u0000\u0000\u00df\u00e0\u0005&\u0000\u0000"+
		"\u00e0\u00e1\u0005w\u0000\u0000\u00e1\u00e2\u0003\b\u0004\u0000\u00e2"+
		"\u00e3\u0005x\u0000\u0000\u00e3\u00e7\u0005{\u0000\u0000\u00e4\u00e6\u0003"+
		"\u001a\r\u0000\u00e5\u00e4\u0001\u0000\u0000\u0000\u00e6\u00e9\u0001\u0000"+
		"\u0000\u0000\u00e7\u00e5\u0001\u0000\u0000\u0000\u00e7\u00e8\u0001\u0000"+
		"\u0000\u0000\u00e8\u00f1\u0001\u0000\u0000\u0000\u00e9\u00e7\u0001\u0000"+
		"\u0000\u0000\u00ea\u00ee\u0003\u001c\u000e\u0000\u00eb\u00ed\u0003\u001a"+
		"\r\u0000\u00ec\u00eb\u0001\u0000\u0000\u0000\u00ed\u00f0\u0001\u0000\u0000"+
		"\u0000\u00ee\u00ec\u0001\u0000\u0000\u0000\u00ee\u00ef\u0001\u0000\u0000"+
		"\u0000\u00ef\u00f2\u0001\u0000\u0000\u0000\u00f0\u00ee\u0001\u0000\u0000"+
		"\u0000\u00f1\u00ea\u0001\u0000\u0000\u0000\u00f1\u00f2\u0001\u0000\u0000"+
		"\u0000\u00f2\u00f3\u0001\u0000\u0000\u0000\u00f3\u00f4\u0005|\u0000\u0000"+
		"\u00f4\u0019\u0001\u0000\u0000\u0000\u00f5\u00f6\u0005\u0010\u0000\u0000"+
		"\u00f6\u00f7\u0003\b\u0004\u0000\u00f7\u00fb\u0005s\u0000\u0000\u00f8"+
		"\u00fa\u0003\u0002\u0001\u0000\u00f9\u00f8\u0001\u0000\u0000\u0000\u00fa"+
		"\u00fd\u0001\u0000\u0000\u0000\u00fb\u00f9\u0001\u0000\u0000\u0000\u00fb"+
		"\u00fc\u0001\u0000\u0000\u0000\u00fc\u001b\u0001\u0000\u0000\u0000\u00fd"+
		"\u00fb\u0001\u0000\u0000\u0000\u00fe\u00ff\u0005\u0015\u0000\u0000\u00ff"+
		"\u0103\u0005s\u0000\u0000\u0100\u0102\u0003\u0002\u0001\u0000\u0101\u0100"+
		"\u0001\u0000\u0000\u0000\u0102\u0105\u0001\u0000\u0000\u0000\u0103\u0101"+
		"\u0001\u0000\u0000\u0000\u0103\u0104\u0001\u0000\u0000\u0000\u0104\u001d"+
		"\u0001\u0000\u0000\u0000\u0105\u0103\u0001\u0000\u0000\u0000\u0106\u0107"+
		"\u0005)\u0000\u0000\u0107\u0108\u0003\u0004\u0002\u0000\u0108\u010a\u0003"+
		" \u0010\u0000\u0109\u010b\u0003\"\u0011\u0000\u010a\u0109\u0001\u0000"+
		"\u0000\u0000\u010a\u010b\u0001\u0000\u0000\u0000\u010b\u0111\u0001\u0000"+
		"\u0000\u0000\u010c\u010d\u0005)\u0000\u0000\u010d\u010e\u0003\u0004\u0002"+
		"\u0000\u010e\u010f\u0003\"\u0011\u0000\u010f\u0111\u0001\u0000\u0000\u0000"+
		"\u0110\u0106\u0001\u0000\u0000\u0000\u0110\u010c\u0001\u0000\u0000\u0000"+
		"\u0111\u001f\u0001\u0000\u0000\u0000\u0112\u0116\u0005\u0011\u0000\u0000"+
		"\u0113\u0114\u0005w\u0000\u0000\u0114\u0115\u0005}\u0000\u0000\u0115\u0117"+
		"\u0005x\u0000\u0000\u0116\u0113\u0001\u0000\u0000\u0000\u0116\u0117\u0001"+
		"\u0000\u0000\u0000\u0117\u0118\u0001\u0000\u0000\u0000\u0118\u0119\u0003"+
		"\u0004\u0002\u0000\u0119!\u0001\u0000\u0000\u0000\u011a\u011b\u0005\u001b"+
		"\u0000\u0000\u011b\u011c\u0003\u0004\u0002\u0000\u011c#\u0001\u0000\u0000"+
		"\u0000\u011d\u011f\u00050\u0000\u0000\u011e\u011d\u0001\u0000\u0000\u0000"+
		"\u011e\u011f\u0001\u0000\u0000\u0000\u011f\u0120\u0001\u0000\u0000\u0000"+
		"\u0120\u0122\u0005\u001d\u0000\u0000\u0121\u0123\u0005F\u0000\u0000\u0122"+
		"\u0121\u0001\u0000\u0000\u0000\u0122\u0123\u0001\u0000\u0000\u0000\u0123"+
		"\u0124\u0001\u0000\u0000\u0000\u0124\u0125\u0005}\u0000\u0000\u0125\u0127"+
		"\u0005w\u0000\u0000\u0126\u0128\u00034\u001a\u0000\u0127\u0126\u0001\u0000"+
		"\u0000\u0000\u0127\u0128\u0001\u0000\u0000\u0000\u0128\u0129\u0001\u0000"+
		"\u0000\u0000\u0129\u012a\u0005x\u0000\u0000\u012a\u012b\u0003\u0004\u0002"+
		"\u0000\u012b%\u0001\u0000\u0000\u0000\u012c\u012e\u00050\u0000\u0000\u012d"+
		"\u012c\u0001\u0000\u0000\u0000\u012d\u012e\u0001\u0000\u0000\u0000\u012e"+
		"\u012f\u0001\u0000\u0000\u0000\u012f\u0131\u0005\u001d\u0000\u0000\u0130"+
		"\u0132\u0005F\u0000\u0000\u0131\u0130\u0001\u0000\u0000\u0000\u0131\u0132"+
		"\u0001\u0000\u0000\u0000\u0132\u0134\u0001\u0000\u0000\u0000\u0133\u0135"+
		"\u0005}\u0000\u0000\u0134\u0133\u0001\u0000\u0000\u0000\u0134\u0135\u0001"+
		"\u0000\u0000\u0000\u0135\u0136\u0001\u0000\u0000\u0000\u0136\u0138\u0005"+
		"w\u0000\u0000\u0137\u0139\u00034\u001a\u0000\u0138\u0137\u0001\u0000\u0000"+
		"\u0000\u0138\u0139\u0001\u0000\u0000\u0000\u0139\u013a\u0001\u0000\u0000"+
		"\u0000\u013a\u013b\u0005x\u0000\u0000\u013b\u013c\u0003\u0004\u0002\u0000"+
		"\u013c\'\u0001\u0000\u0000\u0000\u013d\u013e\u0005\u0012\u0000\u0000\u013e"+
		"\u0141\u0005}\u0000\u0000\u013f\u0140\u0005\u001a\u0000\u0000\u0140\u0142"+
		"\u0003B!\u0000\u0141\u013f\u0001\u0000\u0000\u0000\u0141\u0142\u0001\u0000"+
		"\u0000\u0000\u0142\u0143\u0001\u0000\u0000\u0000\u0143\u0144\u0003,\u0016"+
		"\u0000\u0144)\u0001\u0000\u0000\u0000\u0145\u0147\u0005\u0012\u0000\u0000"+
		"\u0146\u0148\u0005}\u0000\u0000\u0147\u0146\u0001\u0000\u0000\u0000\u0147"+
		"\u0148\u0001\u0000\u0000\u0000\u0148\u014b\u0001\u0000\u0000\u0000\u0149"+
		"\u014a\u0005\u001a\u0000\u0000\u014a\u014c\u0003B!\u0000\u014b\u0149\u0001"+
		"\u0000\u0000\u0000\u014b\u014c\u0001\u0000\u0000\u0000\u014c\u014d\u0001"+
		"\u0000\u0000\u0000\u014d\u014e\u0003,\u0016\u0000\u014e+\u0001\u0000\u0000"+
		"\u0000\u014f\u0153\u0005{\u0000\u0000\u0150\u0152\u0003.\u0017\u0000\u0151"+
		"\u0150\u0001\u0000\u0000\u0000\u0152\u0155\u0001\u0000\u0000\u0000\u0153"+
		"\u0151\u0001\u0000\u0000\u0000\u0153\u0154\u0001\u0000\u0000\u0000\u0154"+
		"\u0156\u0001\u0000\u0000\u0000\u0155\u0153\u0001\u0000\u0000\u0000\u0156"+
		"\u0157\u0005|\u0000\u0000\u0157-\u0001\u0000\u0000\u0000\u0158\u015a\u0005"+
		"4\u0000\u0000\u0159\u0158\u0001\u0000\u0000\u0000\u0159\u015a\u0001\u0000"+
		"\u0000\u0000\u015a\u015b\u0001\u0000\u0000\u0000\u015b\u015c\u0003V+\u0000"+
		"\u015c\u015d\u00030\u0018\u0000\u015d\u015f\u0005w\u0000\u0000\u015e\u0160"+
		"\u00034\u001a\u0000\u015f\u015e\u0001\u0000\u0000\u0000\u015f\u0160\u0001"+
		"\u0000\u0000\u0000\u0160\u0161\u0001\u0000\u0000\u0000\u0161\u0162\u0005"+
		"x\u0000\u0000\u0162\u0163\u0003\u0004\u0002\u0000\u0163\u0183\u0001\u0000"+
		"\u0000\u0000\u0164\u0166\u00054\u0000\u0000\u0165\u0164\u0001\u0000\u0000"+
		"\u0000\u0165\u0166\u0001\u0000\u0000\u0000\u0166\u0168\u0001\u0000\u0000"+
		"\u0000\u0167\u0169\u00050\u0000\u0000\u0168\u0167\u0001\u0000\u0000\u0000"+
		"\u0168\u0169\u0001\u0000\u0000\u0000\u0169\u016b\u0001\u0000\u0000\u0000"+
		"\u016a\u016c\u0005F\u0000\u0000\u016b\u016a\u0001\u0000\u0000\u0000\u016b"+
		"\u016c\u0001\u0000\u0000\u0000\u016c\u016d\u0001\u0000\u0000\u0000\u016d"+
		"\u016e\u00030\u0018\u0000\u016e\u0170\u0005w\u0000\u0000\u016f\u0171\u0003"+
		"4\u001a\u0000\u0170\u016f\u0001\u0000\u0000\u0000\u0170\u0171\u0001\u0000"+
		"\u0000\u0000\u0171\u0172\u0001\u0000\u0000\u0000\u0172\u0173\u0005x\u0000"+
		"\u0000\u0173\u0174\u0003\u0004\u0002\u0000\u0174\u0183\u0001\u0000\u0000"+
		"\u0000\u0175\u0177\u00054\u0000\u0000\u0176\u0175\u0001\u0000\u0000\u0000"+
		"\u0176\u0177\u0001\u0000\u0000\u0000\u0177\u0178\u0001\u0000\u0000\u0000"+
		"\u0178\u017b\u00030\u0018\u0000\u0179\u017a\u0005L\u0000\u0000\u017a\u017c"+
		"\u0003B!\u0000\u017b\u0179\u0001\u0000\u0000\u0000\u017b\u017c\u0001\u0000"+
		"\u0000\u0000\u017c\u017d\u0001\u0000\u0000\u0000\u017d\u017e\u0003\u0006"+
		"\u0003\u0000\u017e\u0183\u0001\u0000\u0000\u0000\u017f\u0180\u00054\u0000"+
		"\u0000\u0180\u0183\u0003\u0004\u0002\u0000\u0181\u0183\u0005v\u0000\u0000"+
		"\u0182\u0159\u0001\u0000\u0000\u0000\u0182\u0165\u0001\u0000\u0000\u0000"+
		"\u0182\u0176\u0001\u0000\u0000\u0000\u0182\u017f\u0001\u0000\u0000\u0000"+
		"\u0182\u0181\u0001\u0000\u0000\u0000\u0183/\u0001\u0000\u0000\u0000\u0184"+
		"\u0187\u0003T*\u0000\u0185\u0187\u0005~\u0000\u0000\u0186\u0184\u0001"+
		"\u0000\u0000\u0000\u0186\u0185\u0001\u0000\u0000\u0000\u01871\u0001\u0000"+
		"\u0000\u0000\u0188\u018a\u00050\u0000\u0000\u0189\u0188\u0001\u0000\u0000"+
		"\u0000\u0189\u018a\u0001\u0000\u0000\u0000\u018a\u0191\u0001\u0000\u0000"+
		"\u0000\u018b\u0192\u0005}\u0000\u0000\u018c\u018e\u0005w\u0000\u0000\u018d"+
		"\u018f\u00034\u001a\u0000\u018e\u018d\u0001\u0000\u0000\u0000\u018e\u018f"+
		"\u0001\u0000\u0000\u0000\u018f\u0190\u0001\u0000\u0000\u0000\u0190\u0192"+
		"\u0005x\u0000\u0000\u0191\u018b\u0001\u0000\u0000\u0000\u0191\u018c\u0001"+
		"\u0000\u0000\u0000\u0192\u0193\u0001\u0000\u0000\u0000\u0193\u0196\u0005"+
		"o\u0000\u0000\u0194\u0197\u0003\u0004\u0002\u0000\u0195\u0197\u0003B!"+
		"\u0000\u0196\u0194\u0001\u0000\u0000\u0000\u0196\u0195\u0001\u0000\u0000"+
		"\u0000\u01973\u0001\u0000\u0000\u0000\u0198\u019d\u00036\u001b\u0000\u0199"+
		"\u019a\u0005u\u0000\u0000\u019a\u019c\u00036\u001b\u0000\u019b\u0199\u0001"+
		"\u0000\u0000\u0000\u019c\u019f\u0001\u0000\u0000\u0000\u019d\u019b\u0001"+
		"\u0000\u0000\u0000\u019d\u019e\u0001\u0000\u0000\u0000\u019e\u01a3\u0001"+
		"\u0000\u0000\u0000\u019f\u019d\u0001\u0000\u0000\u0000\u01a0\u01a1\u0005"+
		"u\u0000\u0000\u01a1\u01a4\u00038\u001c\u0000\u01a2\u01a4\u0005u\u0000"+
		"\u0000\u01a3\u01a0\u0001\u0000\u0000\u0000\u01a3\u01a2\u0001\u0000\u0000"+
		"\u0000\u01a3\u01a4\u0001\u0000\u0000\u0000\u01a4\u01a7\u0001\u0000\u0000"+
		"\u0000\u01a5\u01a7\u00038\u001c\u0000\u01a6\u0198\u0001\u0000\u0000\u0000"+
		"\u01a6\u01a5\u0001\u0000\u0000\u0000\u01a75\u0001\u0000\u0000\u0000\u01a8"+
		"\u01ab\u0005}\u0000\u0000\u01a9\u01ab\u0003\u0012\t\u0000\u01aa\u01a8"+
		"\u0001\u0000\u0000\u0000\u01aa\u01a9\u0001\u0000\u0000\u0000\u01ab\u01ae"+
		"\u0001\u0000\u0000\u0000\u01ac\u01ad\u0005L\u0000\u0000\u01ad\u01af\u0003"+
		"B!\u0000\u01ae\u01ac\u0001\u0000\u0000\u0000\u01ae\u01af\u0001\u0000\u0000"+
		"\u0000\u01af7\u0001\u0000\u0000\u0000\u01b0\u01b1\u0005p\u0000\u0000\u01b1"+
		"\u01b2\u0005}\u0000\u0000\u01b29\u0001\u0000\u0000\u0000\u01b3\u01b4\u0005"+
		"-\u0000\u0000\u01b4\u01b5\u0005w\u0000\u0000\u01b5\u01b6\u0003\b\u0004"+
		"\u0000\u01b6\u01b7\u0005x\u0000\u0000\u01b7\u01b8\u0003\u0002\u0001\u0000"+
		"\u01b8\u01e5\u0001\u0000\u0000\u0000\u01b9\u01ba\u0005\u0017\u0000\u0000"+
		"\u01ba\u01bb\u0003\u0002\u0001\u0000\u01bb\u01bc\u0005-\u0000\u0000\u01bc"+
		"\u01bd\u0005w\u0000\u0000\u01bd\u01be\u0003\b\u0004\u0000\u01be\u01c0"+
		"\u0005x\u0000\u0000\u01bf\u01c1\u0005v\u0000\u0000\u01c0\u01bf\u0001\u0000"+
		"\u0000\u0000\u01c0\u01c1\u0001\u0000\u0000\u0000\u01c1\u01e5\u0001\u0000"+
		"\u0000\u0000\u01c2\u01c3\u0005\u001c\u0000\u0000\u01c3\u01c5\u0005w\u0000"+
		"\u0000\u01c4\u01c6\u0003<\u001e\u0000\u01c5\u01c4\u0001\u0000\u0000\u0000"+
		"\u01c5\u01c6\u0001\u0000\u0000\u0000\u01c6\u01c7\u0001\u0000\u0000\u0000"+
		"\u01c7\u01c9\u0005v\u0000\u0000\u01c8\u01ca\u0003\b\u0004\u0000\u01c9"+
		"\u01c8\u0001\u0000\u0000\u0000\u01c9\u01ca\u0001\u0000\u0000\u0000\u01ca"+
		"\u01cb\u0001\u0000\u0000\u0000\u01cb\u01cd\u0005v\u0000\u0000\u01cc\u01ce"+
		"\u0003\b\u0004\u0000\u01cd\u01cc\u0001\u0000\u0000\u0000\u01cd\u01ce\u0001"+
		"\u0000\u0000\u0000\u01ce\u01cf\u0001\u0000\u0000\u0000\u01cf\u01d0\u0005"+
		"x\u0000\u0000\u01d0\u01e5\u0003\u0002\u0001\u0000\u01d1\u01d2\u0005\u001c"+
		"\u0000\u0000\u01d2\u01d3\u0005w\u0000\u0000\u01d3\u01d4\u0003>\u001f\u0000"+
		"\u01d4\u01d5\u0005 \u0000\u0000\u01d5\u01d6\u0003B!\u0000\u01d6\u01d7"+
		"\u0005x\u0000\u0000\u01d7\u01d8\u0003\u0002\u0001\u0000\u01d8\u01e5\u0001"+
		"\u0000\u0000\u0000\u01d9\u01db\u0005\u001c\u0000\u0000\u01da\u01dc\u0005"+
		"1\u0000\u0000\u01db\u01da\u0001\u0000\u0000\u0000\u01db\u01dc\u0001\u0000"+
		"\u0000\u0000\u01dc\u01dd\u0001\u0000\u0000\u0000\u01dd\u01de\u0005w\u0000"+
		"\u0000\u01de\u01df\u0003>\u001f\u0000\u01df\u01e0\u0003@ \u0000\u01e0"+
		"\u01e1\u0003B!\u0000\u01e1\u01e2\u0005x\u0000\u0000\u01e2\u01e3\u0003"+
		"\u0002\u0001\u0000\u01e3\u01e5\u0001\u0000\u0000\u0000\u01e4\u01b3\u0001"+
		"\u0000\u0000\u0000\u01e4\u01b9\u0001\u0000\u0000\u0000\u01e4\u01c2\u0001"+
		"\u0000\u0000\u0000\u01e4\u01d1\u0001\u0000\u0000\u0000\u01e4\u01d9\u0001"+
		"\u0000\u0000\u0000\u01e5;\u0001\u0000\u0000\u0000\u01e6\u01e9\u0003\f"+
		"\u0006\u0000\u01e7\u01e9\u0003\b\u0004\u0000\u01e8\u01e6\u0001\u0000\u0000"+
		"\u0000\u01e8\u01e7\u0001\u0000\u0000\u0000\u01e9=\u0001\u0000\u0000\u0000"+
		"\u01ea\u01ed\u0007\u0001\u0000\u0000\u01eb\u01ee\u0005}\u0000\u0000\u01ec"+
		"\u01ee\u0003\u0012\t\u0000\u01ed\u01eb\u0001\u0000\u0000\u0000\u01ed\u01ec"+
		"\u0001\u0000\u0000\u0000\u01ee\u01f1\u0001\u0000\u0000\u0000\u01ef\u01f1"+
		"\u0005}\u0000\u0000\u01f0\u01ea\u0001\u0000\u0000\u0000\u01f0\u01ef\u0001"+
		"\u0000\u0000\u0000\u01f1?\u0001\u0000\u0000\u0000\u01f2\u01f3\u0004 \u0007"+
		"\u0000\u01f3\u01f4\u0005}\u0000\u0000\u01f4A\u0001\u0000\u0000\u0000\u01f5"+
		"\u01f6\u0006!\uffff\uffff\u0000\u01f6\u01f7\u0005#\u0000\u0000\u01f7\u01f9"+
		"\u0003F#\u0000\u01f8\u01fa\u0003H$\u0000\u01f9\u01f8\u0001\u0000\u0000"+
		"\u0000\u01f9\u01fa\u0001\u0000\u0000\u0000\u01fa\u020a\u0001\u0000\u0000"+
		"\u0000\u01fb\u01fc\u0007\u0002\u0000\u0000\u01fc\u020a\u0003B!\u0014\u01fd"+
		"\u020a\u00032\u0019\u0000\u01fe\u020a\u0003&\u0013\u0000\u01ff\u020a\u0003"+
		"*\u0015\u0000\u0200\u0206\u0005/\u0000\u0000\u0201\u0203\u0004!\b\u0000"+
		"\u0202\u0204\u0005F\u0000\u0000\u0203\u0202\u0001\u0000\u0000\u0000\u0203"+
		"\u0204\u0001\u0000\u0000\u0000\u0204\u0205\u0001\u0000\u0000\u0000\u0205"+
		"\u0207\u0003B!\u0000\u0206\u0201\u0001\u0000\u0000\u0000\u0206\u0207\u0001"+
		"\u0000\u0000\u0000\u0207\u020a\u0001\u0000\u0000\u0000\u0208\u020a\u0003"+
		"L&\u0000\u0209\u01f5\u0001\u0000\u0000\u0000\u0209\u01fb\u0001\u0000\u0000"+
		"\u0000\u0209\u01fd\u0001\u0000\u0000\u0000\u0209\u01fe\u0001\u0000\u0000"+
		"\u0000\u0209\u01ff\u0001\u0000\u0000\u0000\u0209\u0200\u0001\u0000\u0000"+
		"\u0000\u0209\u0208\u0001\u0000\u0000\u0000\u020a\u0255\u0001\u0000\u0000"+
		"\u0000\u020b\u020c\n\u0013\u0000\u0000\u020c\u020d\u0005I\u0000\u0000"+
		"\u020d\u0254\u0003B!\u0013\u020e\u020f\n\u0012\u0000\u0000\u020f\u0210"+
		"\u0007\u0003\u0000\u0000\u0210\u0254\u0003B!\u0013\u0211\u0212\n\u0011"+
		"\u0000\u0000\u0212\u0213\u0007\u0004\u0000\u0000\u0213\u0254\u0003B!\u0012"+
		"\u0214\u0215\n\u0010\u0000\u0000\u0215\u0216\u0007\u0005\u0000\u0000\u0216"+
		"\u0254\u0003B!\u0011\u0217\u0218\n\u000f\u0000\u0000\u0218\u0219\u0007"+
		"\u0006\u0000\u0000\u0219\u0254\u0003B!\u0010\u021a\u021b\n\u000e\u0000"+
		"\u0000\u021b\u021c\u0007\u0007\u0000\u0000\u021c\u0254\u0003B!\u000f\u021d"+
		"\u021e\n\r\u0000\u0000\u021e\u021f\u0005h\u0000\u0000\u021f\u0254\u0003"+
		"B!\u000e\u0220\u0221\n\f\u0000\u0000\u0221\u0222\u0005j\u0000\u0000\u0222"+
		"\u0254\u0003B!\r\u0223\u0224\n\u000b\u0000\u0000\u0224\u0225\u0005i\u0000"+
		"\u0000\u0225\u0254\u0003B!\f\u0226\u0227\n\n\u0000\u0000\u0227\u0228\u0005"+
		"d\u0000\u0000\u0228\u0254\u0003B!\u000b\u0229\u022a\n\t\u0000\u0000\u022a"+
		"\u022b\u0005e\u0000\u0000\u022b\u0254\u0003B!\n\u022c\u022d\n\b\u0000"+
		"\u0000\u022d\u022e\u0005g\u0000\u0000\u022e\u0254\u0003B!\t\u022f\u0230"+
		"\n\u0006\u0000\u0000\u0230\u0231\u0007\b\u0000\u0000\u0231\u0254\u0003"+
		"B!\u0006\u0232\u0233\n\u001d\u0000\u0000\u0233\u0234\u0005t\u0000\u0000"+
		"\u0234\u0254\u0003X,\u0000\u0235\u0236\n\u001c\u0000\u0000\u0236\u0237"+
		"\u0005y\u0000\u0000\u0237\u0238\u0003B!\u0000\u0238\u0239\u0005z\u0000"+
		"\u0000\u0239\u0254\u0001\u0000\u0000\u0000\u023a\u023b\n\u001b\u0000\u0000"+
		"\u023b\u023c\u0005q\u0000\u0000\u023c\u0254\u0003X,\u0000\u023d\u023e"+
		"\n\u001a\u0000\u0000\u023e\u023f\u0005q\u0000\u0000\u023f\u0240\u0005"+
		"y\u0000\u0000\u0240\u0241\u0003B!\u0000\u0241\u0242\u0005z\u0000\u0000"+
		"\u0242\u0254\u0001\u0000\u0000\u0000\u0243\u0244\n\u0019\u0000\u0000\u0244"+
		"\u0245\u0005q\u0000\u0000\u0245\u0254\u0003H$\u0000\u0246\u0247\n\u0017"+
		"\u0000\u0000\u0247\u0254\u0003H$\u0000\u0248\u0249\n\u0016\u0000\u0000"+
		"\u0249\u0254\u0003\\.\u0000\u024a\u024b\n\u0015\u0000\u0000\u024b\u024c"+
		"\u0004!\u001e\u0000\u024c\u0254\u0007\t\u0000\u0000\u024d\u024e\n\u0007"+
		"\u0000\u0000\u024e\u024f\u0005r\u0000\u0000\u024f\u0250\u0003B!\u0000"+
		"\u0250\u0251\u0005s\u0000\u0000\u0251\u0252\u0003D\"\u0000\u0252\u0254"+
		"\u0001\u0000\u0000\u0000\u0253\u020b\u0001\u0000\u0000\u0000\u0253\u020e"+
		"\u0001\u0000\u0000\u0000\u0253\u0211\u0001\u0000\u0000\u0000\u0253\u0214"+
		"\u0001\u0000\u0000\u0000\u0253\u0217\u0001\u0000\u0000\u0000\u0253\u021a"+
		"\u0001\u0000\u0000\u0000\u0253\u021d\u0001\u0000\u0000\u0000\u0253\u0220"+
		"\u0001\u0000\u0000\u0000\u0253\u0223\u0001\u0000\u0000\u0000\u0253\u0226"+
		"\u0001\u0000\u0000\u0000\u0253\u0229\u0001\u0000\u0000\u0000\u0253\u022c"+
		"\u0001\u0000\u0000\u0000\u0253\u022f\u0001\u0000\u0000\u0000\u0253\u0232"+
		"\u0001\u0000\u0000\u0000\u0253\u0235\u0001\u0000\u0000\u0000\u0253\u023a"+
		"\u0001\u0000\u0000\u0000\u0253\u023d\u0001\u0000\u0000\u0000\u0253\u0243"+
		"\u0001\u0000\u0000\u0000\u0253\u0246\u0001\u0000\u0000\u0000\u0253\u0248"+
		"\u0001\u0000\u0000\u0000\u0253\u024a\u0001\u0000\u0000\u0000\u0253\u024d"+
		"\u0001\u0000\u0000\u0000\u0254\u0257\u0001\u0000\u0000\u0000\u0255\u0253"+
		"\u0001\u0000\u0000\u0000\u0255\u0256\u0001\u0000\u0000\u0000\u0256C\u0001"+
		"\u0000\u0000\u0000\u0257\u0255\u0001\u0000\u0000\u0000\u0258\u0259\u0003"+
		"B!\u0000\u0259E\u0001\u0000\u0000\u0000\u025a\u0263\u0003L&\u0000\u025b"+
		"\u025c\u0005t\u0000\u0000\u025c\u0262\u0003X,\u0000\u025d\u025e\u0005"+
		"y\u0000\u0000\u025e\u025f\u0003B!\u0000\u025f\u0260\u0005z\u0000\u0000"+
		"\u0260\u0262\u0001\u0000\u0000\u0000\u0261\u025b\u0001\u0000\u0000\u0000"+
		"\u0261\u025d\u0001\u0000\u0000\u0000\u0262\u0265\u0001\u0000\u0000\u0000"+
		"\u0263\u0261\u0001\u0000\u0000\u0000\u0263\u0264\u0001\u0000\u0000\u0000"+
		"\u0264\u026c\u0001\u0000\u0000\u0000\u0265\u0263\u0001\u0000\u0000\u0000"+
		"\u0266\u0267\u0005#\u0000\u0000\u0267\u0269\u0003F#\u0000\u0268\u026a"+
		"\u0003H$\u0000\u0269\u0268\u0001\u0000\u0000\u0000\u0269\u026a\u0001\u0000"+
		"\u0000\u0000\u026a\u026c\u0001\u0000\u0000\u0000\u026b\u025a\u0001\u0000"+
		"\u0000\u0000\u026b\u0266\u0001\u0000\u0000\u0000\u026cG\u0001\u0000\u0000"+
		"\u0000\u026d\u0279\u0005w\u0000\u0000\u026e\u0273\u0003J%\u0000\u026f"+
		"\u0270\u0005u\u0000\u0000\u0270\u0272\u0003J%\u0000\u0271\u026f\u0001"+
		"\u0000\u0000\u0000\u0272\u0275\u0001\u0000\u0000\u0000\u0273\u0271\u0001"+
		"\u0000\u0000\u0000\u0273\u0274\u0001\u0000\u0000\u0000\u0274\u0277\u0001"+
		"\u0000\u0000\u0000\u0275\u0273\u0001\u0000\u0000\u0000\u0276\u0278\u0005"+
		"u\u0000\u0000\u0277\u0276\u0001\u0000\u0000\u0000\u0277\u0278\u0001\u0000"+
		"\u0000\u0000\u0278\u027a\u0001\u0000\u0000\u0000\u0279\u026e\u0001\u0000"+
		"\u0000\u0000\u0279\u027a\u0001\u0000\u0000\u0000\u027a\u027b\u0001\u0000"+
		"\u0000\u0000\u027b\u027c\u0005x\u0000\u0000\u027cI\u0001\u0000\u0000\u0000"+
		"\u027d\u027f\u0005p\u0000\u0000\u027e\u027d\u0001\u0000\u0000\u0000\u027e"+
		"\u027f\u0001\u0000\u0000\u0000\u027f\u0280\u0001\u0000\u0000\u0000\u0280"+
		"\u0281\u0003B!\u0000\u0281K\u0001\u0000\u0000\u0000\u0282\u028d\u0005"+
		"}\u0000\u0000\u0283\u028d\u0005\'\u0000\u0000\u0284\u028d\u0005%\u0000"+
		"\u0000\u0285\u028d\u0003Z-\u0000\u0286\u028d\u0003N\'\u0000\u0287\u028d"+
		"\u0003P(\u0000\u0288\u0289\u0005w\u0000\u0000\u0289\u028a\u0003\b\u0004"+
		"\u0000\u028a\u028b\u0005x\u0000\u0000\u028b\u028d\u0001\u0000\u0000\u0000"+
		"\u028c\u0282\u0001\u0000\u0000\u0000\u028c\u0283\u0001\u0000\u0000\u0000"+
		"\u028c\u0284\u0001\u0000\u0000\u0000\u028c\u0285\u0001\u0000\u0000\u0000"+
		"\u028c\u0286\u0001\u0000\u0000\u0000\u028c\u0287\u0001\u0000\u0000\u0000"+
		"\u028c\u0288\u0001\u0000\u0000\u0000\u028dM\u0001\u0000\u0000\u0000\u028e"+
		"\u0290\u0005y\u0000\u0000\u028f\u0291\u0003J%\u0000\u0290\u028f\u0001"+
		"\u0000\u0000\u0000\u0290\u0291\u0001\u0000\u0000\u0000\u0291\u0298\u0001"+
		"\u0000\u0000\u0000\u0292\u0294\u0005u\u0000\u0000\u0293\u0295\u0003J%"+
		"\u0000\u0294\u0293\u0001\u0000\u0000\u0000\u0294\u0295\u0001\u0000\u0000"+
		"\u0000\u0295\u0297\u0001\u0000\u0000\u0000\u0296\u0292\u0001\u0000\u0000"+
		"\u0000\u0297\u029a\u0001\u0000\u0000\u0000\u0298\u0296\u0001\u0000\u0000"+
		"\u0000\u0298\u0299\u0001\u0000\u0000\u0000\u0299\u029b\u0001\u0000\u0000"+
		"\u0000\u029a\u0298\u0001\u0000\u0000\u0000\u029b\u029c\u0005z\u0000\u0000"+
		"\u029cO\u0001\u0000\u0000\u0000\u029d\u02a9\u0005{\u0000\u0000\u029e\u02a3"+
		"\u0003R)\u0000\u029f\u02a0\u0005u\u0000\u0000\u02a0\u02a2\u0003R)\u0000"+
		"\u02a1\u029f\u0001\u0000\u0000\u0000\u02a2\u02a5\u0001\u0000\u0000\u0000"+
		"\u02a3\u02a1\u0001\u0000\u0000\u0000\u02a3\u02a4\u0001\u0000\u0000\u0000"+
		"\u02a4\u02a7\u0001\u0000\u0000\u0000\u02a5\u02a3\u0001\u0000\u0000\u0000"+
		"\u02a6\u02a8\u0005u\u0000\u0000\u02a7\u02a6\u0001\u0000\u0000\u0000\u02a7"+
		"\u02a8\u0001\u0000\u0000\u0000\u02a8\u02aa\u0001\u0000\u0000\u0000\u02a9"+
		"\u029e\u0001\u0000\u0000\u0000\u02a9\u02aa\u0001\u0000\u0000\u0000\u02aa"+
		"\u02ab\u0001\u0000\u0000\u0000\u02ab\u02ac\u0005|\u0000\u0000\u02acQ\u0001"+
		"\u0000\u0000\u0000\u02ad\u02ae\u0003T*\u0000\u02ae\u02af\u0005s\u0000"+
		"\u0000\u02af\u02b0\u0003B!\u0000\u02b0\u02d0\u0001\u0000\u0000\u0000\u02b1"+
		"\u02b3\u00050\u0000\u0000\u02b2\u02b1\u0001\u0000\u0000\u0000\u02b2\u02b3"+
		"\u0001\u0000\u0000\u0000\u02b3\u02b5\u0001\u0000\u0000\u0000\u02b4\u02b6"+
		"\u0005F\u0000\u0000\u02b5\u02b4\u0001\u0000\u0000\u0000\u02b5\u02b6\u0001"+
		"\u0000\u0000\u0000\u02b6\u02b7\u0001\u0000\u0000\u0000\u02b7\u02b8\u0003"+
		"T*\u0000\u02b8\u02ba\u0005w\u0000\u0000\u02b9\u02bb\u00034\u001a\u0000"+
		"\u02ba\u02b9\u0001\u0000\u0000\u0000\u02ba\u02bb\u0001\u0000\u0000\u0000"+
		"\u02bb\u02bc\u0001\u0000\u0000\u0000\u02bc\u02bd\u0005x\u0000\u0000\u02bd"+
		"\u02be\u0003\u0004\u0002\u0000\u02be\u02d0\u0001\u0000\u0000\u0000\u02bf"+
		"\u02c0\u0003V+\u0000\u02c0\u02c1\u0003T*\u0000\u02c1\u02c3\u0005w\u0000"+
		"\u0000\u02c2\u02c4\u00034\u001a\u0000\u02c3\u02c2\u0001\u0000\u0000\u0000"+
		"\u02c3\u02c4\u0001\u0000\u0000\u0000\u02c4\u02c5\u0001\u0000\u0000\u0000"+
		"\u02c5\u02c6\u0005x\u0000\u0000\u02c6\u02c7\u0003\u0004\u0002\u0000\u02c7"+
		"\u02d0\u0001\u0000\u0000\u0000\u02c8\u02cb\u0005}\u0000\u0000\u02c9\u02ca"+
		"\u0005L\u0000\u0000\u02ca\u02cc\u0003B!\u0000\u02cb\u02c9\u0001\u0000"+
		"\u0000\u0000\u02cb\u02cc\u0001\u0000\u0000\u0000\u02cc\u02d0\u0001\u0000"+
		"\u0000\u0000\u02cd\u02ce\u0005p\u0000\u0000\u02ce\u02d0\u0003B!\u0000"+
		"\u02cf\u02ad\u0001\u0000\u0000\u0000\u02cf\u02b2\u0001\u0000\u0000\u0000"+
		"\u02cf\u02bf\u0001\u0000\u0000\u0000\u02cf\u02c8\u0001\u0000\u0000\u0000"+
		"\u02cf\u02cd\u0001\u0000\u0000\u0000\u02d0S\u0001\u0000\u0000\u0000\u02d1"+
		"\u02da\u0003X,\u0000\u02d2\u02da\u0005\u0001\u0000\u0000\u02d3\u02da\u0005"+
		"B\u0000\u0000\u02d4\u02da\u0005A\u0000\u0000\u02d5\u02d6\u0005y\u0000"+
		"\u0000\u02d6\u02d7\u0003B!\u0000\u02d7\u02d8\u0005z\u0000\u0000\u02d8"+
		"\u02da\u0001\u0000\u0000\u0000\u02d9\u02d1\u0001\u0000\u0000\u0000\u02d9"+
		"\u02d2\u0001\u0000\u0000\u0000\u02d9\u02d3\u0001\u0000\u0000\u0000\u02d9"+
		"\u02d4\u0001\u0000\u0000\u0000\u02d9\u02d5\u0001\u0000\u0000\u0000\u02da"+
		"U\u0001\u0000\u0000\u0000\u02db\u02dc\u0004+ \u0000\u02dc\u02dd\u0005"+
		"}\u0000\u0000\u02ddW\u0001\u0000\u0000\u0000\u02de\u02df\u0007\n\u0000"+
		"\u0000\u02dfY\u0001\u0000\u0000\u0000\u02e0\u02ec\u0005B\u0000\u0000\u02e1"+
		"\u02ec\u0005A\u0000\u0000\u02e2\u02ec\u0005>\u0000\u0000\u02e3\u02ec\u0005"+
		"?\u0000\u0000\u02e4\u02ec\u0005@\u0000\u0000\u02e5\u02ec\u0005=\u0000"+
		"\u0000\u02e6\u02ec\u0005\u0001\u0000\u0000\u02e7\u02ec\u0005;\u0000\u0000"+
		"\u02e8\u02ec\u0005<\u0000\u0000\u02e9\u02ec\u0005\r\u0000\u0000\u02ea"+
		"\u02ec\u0003\\.\u0000\u02eb\u02e0\u0001\u0000\u0000\u0000\u02eb\u02e1"+
		"\u0001\u0000\u0000\u0000\u02eb\u02e2\u0001\u0000\u0000\u0000\u02eb\u02e3"+
		"\u0001\u0000\u0000\u0000\u02eb\u02e4\u0001\u0000\u0000\u0000\u02eb\u02e5"+
		"\u0001\u0000\u0000\u0000\u02eb\u02e6\u0001\u0000\u0000\u0000\u02eb\u02e7"+
		"\u0001\u0000\u0000\u0000\u02eb\u02e8\u0001\u0000\u0000\u0000\u02eb\u02e9"+
		"\u0001\u0000\u0000\u0000\u02eb\u02ea\u0001\u0000\u0000\u0000\u02ec[\u0001"+
		"\u0000\u0000\u0000\u02ed\u02fa\u0005\u0005\u0000\u0000\u02ee\u02ef\u0005"+
		"\u0006\u0000\u0000\u02ef\u02f4\u0003\b\u0004\u0000\u02f0\u02f1\u0005\u0007"+
		"\u0000\u0000\u02f1\u02f3\u0003\b\u0004\u0000\u02f2\u02f0\u0001\u0000\u0000"+
		"\u0000\u02f3\u02f6\u0001\u0000\u0000\u0000\u02f4\u02f2\u0001\u0000\u0000"+
		"\u0000\u02f4\u02f5\u0001\u0000\u0000\u0000\u02f5\u02f7\u0001\u0000\u0000"+
		"\u0000\u02f6\u02f4\u0001\u0000\u0000\u0000\u02f7\u02f8\u0005\b\u0000\u0000"+
		"\u02f8\u02fa\u0001\u0000\u0000\u0000\u02f9\u02ed\u0001\u0000\u0000\u0000"+
		"\u02f9\u02ee\u0001\u0000\u0000\u0000\u02fa]\u0001\u0000\u0000\u0000_a"+
		"w}\u0086\u008d\u0097\u009f\u00a8\u00ab\u00b0\u00b6\u00ba\u00c1\u00c6\u00cc"+
		"\u00d2\u00d9\u00e7\u00ee\u00f1\u00fb\u0103\u010a\u0110\u0116\u011e\u0122"+
		"\u0127\u012d\u0131\u0134\u0138\u0141\u0147\u014b\u0153\u0159\u015f\u0165"+
		"\u0168\u016b\u0170\u0176\u017b\u0182\u0186\u0189\u018e\u0191\u0196\u019d"+
		"\u01a3\u01a6\u01aa\u01ae\u01c0\u01c5\u01c9\u01cd\u01db\u01e4\u01e8\u01ed"+
		"\u01f0\u01f9\u0203\u0206\u0209\u0253\u0255\u0261\u0263\u0269\u026b\u0273"+
		"\u0277\u0279\u027e\u028c\u0290\u0294\u0298\u02a3\u02a7\u02a9\u02b2\u02b5"+
		"\u02ba\u02c3\u02cb\u02cf\u02d9\u02eb\u02f4\u02f9";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}