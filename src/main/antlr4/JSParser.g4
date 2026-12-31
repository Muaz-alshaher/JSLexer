parser grammar JSParser;

options { tokenVocab = JSLexer; }

@parser::members {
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
}

prog
    : statement* EOF # Program
    ;
statement
    : block                                      # BlockStatement
    | functionDecl                               # FunctionDeclaration
    | classDecl                                  # ClassDeclaration
    | variableDecl eos                           # VariableDeclaration
    | ifStmt                                     # IfStatement
    | loopStmt                                   # LoopStatement
    | jumpStatement                              # JumpStmt
    | labelledStmt                               # LabeledStatement
    | switchStmt                                 # SwitchStatement
    | tryStmt                                    # TryStatement
    | {_input.LT(1).getType() != LBRACE
       && _input.LT(1).getType() != FUNCTION
       && _input.LT(1).getType() != CLASS}?
       expressionSequence eos                    # ExpressionStatement
    | SEMI                                       # EmptyStatement
    ;

block
    : LBRACE statement* RBRACE
      # BlockStatementNode
    ;
eos
    : SEMI
      # ExplicitSemicolon

    | {_input.LT(1).getType() == RBRACE}?
      # ImplicitBeforeRightBrace

    | {_input.LT(1).getType() == EOF}?
      # ImplicitAtEOF

    | {lineBreakBefore()}?
      # ImplicitAfterLineBreak
    ;

expressionSequence
    : expression (COMMA expression)*
      # ExpressionSequenceNode
    ;
ifStmt
    : IF LPAREN expressionSequence RPAREN statement (ELSE statement)?
      # IfStatementNode
    ;

variableDecl
    : (VAR | LET) declarator (COMMA declarator)*
      # VariableDeclarationNormal

    | CONST constDeclarator (COMMA constDeclarator)*
      # VariableDeclarationConst
    ;
declarator
    : IDENTIFIER (ASSIGN expression)?
      # VariableDeclarator

    | pattern ASSIGN expression
      # DestructuringDeclarator
    ;

constDeclarator
    : (IDENTIFIER | pattern) ASSIGN expression
      # ConstDeclaratorNode
    ;

pattern
    : arrayLiteral
      # ArrayPattern

    | objectLiteral
      # ObjectPattern
    ;
jumpStatement
    : RETURN ({!lineBreakBefore()}? expressionSequence)? eos
      # ReturnStatement

    | BREAK ({!lineBreakBefore()}? IDENTIFIER)? eos
      # BreakStatement

    | CONTINUE ({!lineBreakBefore()}? IDENTIFIER)? eos
      # ContinueStatement

    | THROW expressionSequence eos
      # ThrowStatement
    ;

labelledStmt
    : IDENTIFIER COLON statement
      # LabeledStatementNode
    ;

switchStmt
    : SWITCH LPAREN expressionSequence RPAREN
      LBRACE caseClause* (defaultClause caseClause*)? RBRACE
      # SwitchStatementNode
    ;

caseClause
    : CASE expressionSequence COLON statement*
      # SwitchCase
    ;

defaultClause
    : DEFAULT COLON statement*
      # DefaultSwitchCase
    ;

tryStmt
    : TRY block catchClause finallyClause?
      # TryStatementWithCatch

    | TRY block finallyClause
      # TryStatementWithoutCatch
    ;

catchClause
    : CATCH (LPAREN IDENTIFIER RPAREN)? block
      # CatchClauseNode
    ;

finallyClause
    : FINALLY block
      # FinallyClauseNode
    ;

functionDecl
    : ASYNC? FUNCTION MULTIPLY? IDENTIFIER
      LPAREN parameters? RPAREN block
      # FunctionDeclarationNode
    ;

functionExpression
    : ASYNC? FUNCTION MULTIPLY? IDENTIFIER?
      LPAREN parameters? RPAREN block
      # FunctionExpressionNode
    ;

classDecl
    : CLASS IDENTIFIER (EXTENDS expression)? classBody
      # ClassDeclarationNode
    ;

classExpression
    : CLASS IDENTIFIER? (EXTENDS expression)? classBody
      # ClassExpressionNode
    ;

classBody
    : LBRACE classMember* RBRACE
      # ClassBodyNode
    ;
classMember
    : STATIC? accessor classKey LPAREN parameters? RPAREN block
      # classAccessor

    | STATIC? ASYNC? MULTIPLY? classKey LPAREN parameters? RPAREN block
      # classMethod

    | STATIC? classKey (ASSIGN expression)? eos
      # classField

    | STATIC block
      # staticBlock

    | SEMI
      # classEmpty
    ;

classKey
    : propertyKey
      # ClassPropertyKey

    | PRIVATE_IDENTIFIER
      # PrivateClassPropertyKey
    ;

arrowFunction
    : ASYNC? (IDENTIFIER | LPAREN parameters? RPAREN)
      ARROW (block | expression)
      # ArrowFunctionNode
    ;

parameters
    : parameter (COMMA parameter)* (COMMA restParameter | COMMA)?
      # ParameterList

    | restParameter
      # RestParameterList
    ;

parameter
    : (IDENTIFIER | pattern) (ASSIGN expression)?
      # ParameterNode
    ;

restParameter
    : ELLIPSIS IDENTIFIER
      # RestParameterEntry
    ;

loopStmt
    : WHILE LPAREN expressionSequence RPAREN statement
        # WhileStatement

    | DO statement WHILE LPAREN expressionSequence RPAREN SEMI?
        # DoWhileStatement

    | FOR LPAREN forInit? SEMI expressionSequence?
      SEMI expressionSequence? RPAREN statement
        # ForStatement

    | FOR LPAREN forTarget IN expression RPAREN statement
        # ForInStatement

    | FOR AWAIT? LPAREN forTarget of expression RPAREN statement
        # ForOfStatement
    ;

forInit
    : variableDecl
      # VariableForInit

    | expressionSequence
      # ExpressionForInit
    ;

forTarget
    : (VAR | LET | CONST) (IDENTIFIER | pattern)
      # DeclarationForTarget

    | IDENTIFIER
      # IdentifierForTarget
    ;

of
    : {_input.LT(1).getText().equals("of")}?
      IDENTIFIER
      # OfKeyword
    ;
expression
    : expression DOT propertyName
      # MemberAccess

    | expression LBRACK expression RBRACK
      # IndexAccess

    | expression OPTIONAL_CHAINING propertyName
      # OptionalMember

    | expression OPTIONAL_CHAINING LBRACK expression RBRACK
      # OptionalIndex

    | expression OPTIONAL_CHAINING arguments
      # OptionalCall

    | NEW newTarget arguments?
      # NewExpression

    | expression arguments
      # CallExpression

    | expression templateLiteral
      # TaggedTemplateExpression

    | expression {!lineBreakBefore()}? (INCREMENT | DECREMENT)
      # UpdateExpression

    | (INCREMENT | DECREMENT | PLUS | MINUS | LOGICAL_NOT
      | BITWISE_NOT | TYPEOF | VOID | DELETE | AWAIT) expression
      # UnaryExpressionNode

    | <assoc=right> expression POWER expression
      # PowerExpression

    | expression (MULTIPLY | DIVIDE | MODULO) expression
      # MultiplicativeExpression

    | expression (PLUS | MINUS) expression
      # AdditiveExpression

    | expression (LSHIFT | RSHIFT | URSHIFT) expression
      # ShiftExpression

    | expression (LESS | GREATER | LESS_EQUAL | GREATER_EQUAL
      | INSTANCEOF | IN) expression
      # RelationalExpression

    | expression (EQUAL | NOT_EQUAL | STRICT_EQUAL | STRICT_NOT_EQUAL) expression
      # EqualityExpression

    | expression BITWISE_AND expression
      # BitwiseAndExpression

    | expression BITWISE_XOR expression
      # BitwiseXorExpression

    | expression BITWISE_OR expression
      # BitwiseOrExpression

    | expression LOGICAL_AND expression
      # LogicalAndExpression

    | expression LOGICAL_OR expression
      # LogicalOrExpression

    | expression NULLISH expression
      # NullishExpression

    | <assoc=right> expression QUESTION expression COLON ternaryElse
      # ConditionalExpression

    | <assoc=right> expression
      ( ASSIGN | PLUS_ASSIGN | MINUS_ASSIGN | MULTIPLY_ASSIGN
      | DIVIDE_ASSIGN | MODULO_ASSIGN | POWER_ASSIGN
      | LSHIFT_ASSIGN | RSHIFT_ASSIGN | URSHIFT_ASSIGN
      | BITAND_ASSIGN | BITOR_ASSIGN | BITXOR_ASSIGN
      | AND_ASSIGN | OR_ASSIGN | NULLISH_ASSIGN ) expression
      # AssignmentExpressionNode

    | arrowFunction
      # ArrowExpression

    | functionExpression
      # FunctionExpressionAlternative

    | classExpression
      # ClassExpressionAlternative

    | YIELD ({!lineBreakBefore()}? MULTIPLY? expression)?
      # YieldExpression

    | primary
      # PrimaryExpression
    ;

ternaryElse
    : expression
      # TernaryElseExpression
    ;

newTarget
    : primary (DOT propertyName | LBRACK expression RBRACK)*
      # NewTargetPath

    | NEW newTarget arguments?
      # NestedNewTarget
    ;

arguments
    : LPAREN (argument (COMMA argument)* COMMA?)? RPAREN
      # ArgumentsList
    ;

argument
    : ELLIPSIS? expression
      # ArgumentNode
    ;

primary
    : IDENTIFIER
      # IdentifierPrimary

    | THIS
      # ThisPrimary

    | SUPER
      # SuperPrimary

    | literal
      # LiteralPrimary

    | arrayLiteral
      # ArrayPrimary

    | objectLiteral
      # ObjectPrimary

    | LPAREN expressionSequence RPAREN
      # ParenthesizedExpression
    ;

arrayLiteral
    : LBRACK argument? (COMMA argument?)* RBRACK
      # ArrayLiteralNode
    ;

objectLiteral
    : LBRACE (property (COMMA property)* COMMA?)? RBRACE
      # ObjectLiteralNode
    ;

property
    : propertyKey COLON expression
      # KeyValueProperty

    | ASYNC? MULTIPLY? propertyKey LPAREN parameters? RPAREN block
      # MethodProperty

    | accessor propertyKey LPAREN parameters? RPAREN block
      # GetterSetterProperty

    | IDENTIFIER (ASSIGN expression)?
      # ShorthandProperty

    | ELLIPSIS expression
      # SpreadProperty
    ;

propertyKey
    : propertyName
      # NamedPropertyKey

    | STRING
      # StringPropertyKey

    | INTEGER
      # IntegerPropertyKey

    | FLOAT
      # FloatPropertyKey

    | LBRACK expression RBRACK
      # ComputedPropertyKey
    ;

accessor
    : {_input.LT(1).getText().equals("get")
       || _input.LT(1).getText().equals("set")}? IDENTIFIER
      # AccessorKeyword
    ;

propertyName
    : IDENTIFIER | PRIVATE_IDENTIFIER | BOOLEAN | NULL
    | BREAK | CASE | CATCH | CLASS | CONST | CONTINUE | DEFAULT | DELETE | DO
    | ELSE | EXPORT | EXTENDS | FINALLY | FOR | FUNCTION | IF | IMPORT | IN
    | INSTANCEOF | LET | NEW | RETURN | SUPER | SWITCH | THIS | THROW | TRY
    | TYPEOF | VAR | VOID | WHILE | WITH | YIELD | ASYNC | AWAIT | DEBUGGER
    | ENUM | STATIC | IMPLEMENTS | INTERFACE | PACKAGE | PRIVATE | PROTECTED | PUBLIC
      # PropertyName
    ;

literal
    :( INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER | BIGINT
    | STRING | BOOLEAN | NULL | REGEX | templateLiteral )
      # LiteralValue
    ;

templateLiteral
    : TEMPLATE_LITERAL
      # TemplateLiteralSimple

    | TEMPLATE_HEAD expressionSequence
      (TEMPLATE_MIDDLE expressionSequence)* TEMPLATE_TAIL
      # TemplateLiteralWithExpressions
    ;