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
    ;
eos
    : SEMI
    | {_input.LT(1).getType() == RBRACE}?
    | {_input.LT(1).getType() == EOF}?
    | {lineBreakBefore()}?
    ;

expressionSequence
    : expression (COMMA expression)*
    ;

ifStmt
    : IF LPAREN expressionSequence RPAREN statement (ELSE statement)?
    ;

variableDecl
    : (VAR | LET) declarator (COMMA declarator)*
    | CONST constDeclarator (COMMA constDeclarator)*
    ;

declarator
    : IDENTIFIER (ASSIGN expression)?
    | pattern ASSIGN expression
    ;

constDeclarator
    : (IDENTIFIER | pattern) ASSIGN expression
    ;

pattern
    : arrayLiteral
    | objectLiteral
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
    ;

switchStmt
    : SWITCH LPAREN expressionSequence RPAREN LBRACE caseClause* (defaultClause caseClause*)? RBRACE
    ;

caseClause
    : CASE expressionSequence COLON statement*
    ;

defaultClause
    : DEFAULT COLON statement*
    ;

tryStmt
    : TRY block catchClause finallyClause?
    | TRY block finallyClause
    ;

catchClause
    : CATCH (LPAREN IDENTIFIER RPAREN)? block
    ;

finallyClause
    : FINALLY block
    ;

functionDecl
    : ASYNC? FUNCTION MULTIPLY? IDENTIFIER
      LPAREN parameters? RPAREN block
    ;

functionExpression
    : ASYNC? FUNCTION MULTIPLY? IDENTIFIER? LPAREN parameters? RPAREN block
    ;

classDecl
    : CLASS IDENTIFIER (EXTENDS expression)? classBody
    ;

classExpression
    : CLASS IDENTIFIER? (EXTENDS expression)? classBody
    ;

classBody
    : LBRACE classMember* RBRACE
    ;

classMember
    : STATIC? accessor classKey LPAREN parameters? RPAREN block          # classAccessor
    | STATIC? ASYNC? MULTIPLY? classKey LPAREN parameters? RPAREN block  # classMethod
    | STATIC? classKey (ASSIGN expression)? eos                          # classField
    | STATIC block                                                       # staticBlock
    | SEMI                                                               # classEmpty
    ;

classKey
    : propertyKey
    | PRIVATE_IDENTIFIER
    ;

arrowFunction
    : ASYNC? (IDENTIFIER | LPAREN parameters? RPAREN) ARROW (block | expression)
    ;

parameters
    : parameter (COMMA parameter)* (COMMA restParameter | COMMA)?
    | restParameter
    ;

parameter
    : (IDENTIFIER | pattern) (ASSIGN expression)?
    ;

restParameter
    : ELLIPSIS IDENTIFIER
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
    | expressionSequence
    ;

forTarget
    : (VAR | LET | CONST) (IDENTIFIER | pattern)
    | IDENTIFIER
    ;

of
    : {_input.LT(1).getText().equals("of")}? IDENTIFIER
    ;
expression
    : expression DOT propertyName                    # memberAccess
    | expression LBRACK expression RBRACK            # indexAccess
    | expression OPTIONAL_CHAINING propertyName      # optionalMember
    | expression OPTIONAL_CHAINING LBRACK expression RBRACK  # optionalIndex
    | expression OPTIONAL_CHAINING arguments         # optionalCall
    | NEW newTarget arguments?                       # newExpr
    | expression arguments                           # call
    | expression templateLiteral                     # taggedTemplate
    | expression {!lineBreakBefore()}? (INCREMENT | DECREMENT)  # postfix
    | (INCREMENT | DECREMENT | PLUS | MINUS | LOGICAL_NOT | BITWISE_NOT
      | TYPEOF | VOID | DELETE | AWAIT) expression   # unary
    | <assoc=right> expression POWER expression      # power
    | expression (MULTIPLY | DIVIDE | MODULO) expression  # multiplicative
    | expression (PLUS | MINUS) expression           # additive
    | expression (LSHIFT | RSHIFT | URSHIFT) expression   # shift
    | expression (LESS | GREATER | LESS_EQUAL | GREATER_EQUAL
      | INSTANCEOF | IN) expression                  # relational
    | expression (EQUAL | NOT_EQUAL | STRICT_EQUAL | STRICT_NOT_EQUAL) expression  # equality
    | expression BITWISE_AND expression              # bitAnd
    | expression BITWISE_XOR expression              # bitXor
    | expression BITWISE_OR expression               # bitOr
    | expression LOGICAL_AND expression              # logicalAnd
    | expression LOGICAL_OR expression               # logicalOr
    | expression NULLISH expression                  # nullish
    | <assoc=right> expression QUESTION expression COLON ternaryElse  # ternary
    | <assoc=right> expression
      ( ASSIGN | PLUS_ASSIGN | MINUS_ASSIGN | MULTIPLY_ASSIGN | DIVIDE_ASSIGN
      | MODULO_ASSIGN | POWER_ASSIGN | LSHIFT_ASSIGN | RSHIFT_ASSIGN | URSHIFT_ASSIGN
      | BITAND_ASSIGN | BITOR_ASSIGN | BITXOR_ASSIGN | AND_ASSIGN | OR_ASSIGN
      | NULLISH_ASSIGN ) expression                  # assignment
    | arrowFunction                                  # arrow
    | functionExpression                             # functionExpr
    | classExpression                                # classExpr
    | YIELD ({!lineBreakBefore()}? MULTIPLY? expression)?  # yield
    | primary                                        # primaryExpr
    ;

ternaryElse
    : expression
    ;

newTarget
    : primary (DOT propertyName | LBRACK expression RBRACK)*
    | NEW newTarget arguments?
    ;

arguments
    : LPAREN (argument (COMMA argument)* COMMA?)? RPAREN
    ;

argument
    : ELLIPSIS? expression
    ;

primary
    : IDENTIFIER
    | THIS
    | SUPER
    | literal
    | arrayLiteral
    | objectLiteral
    | LPAREN expressionSequence RPAREN
    ;

arrayLiteral
    : LBRACK argument? (COMMA argument?)* RBRACK
    ;

objectLiteral
    : LBRACE (property (COMMA property)* COMMA?)? RBRACE
    ;

property
    : propertyKey COLON expression                                       # keyValue
    | ASYNC? MULTIPLY? propertyKey LPAREN parameters? RPAREN block       # method
    | accessor propertyKey LPAREN parameters? RPAREN block               # getterSetter
    | IDENTIFIER (ASSIGN expression)?                                    # shorthand
    | ELLIPSIS expression                                                # spread
    ;

propertyKey
    : propertyName
    | STRING
    | INTEGER | FLOAT
    | LBRACK expression RBRACK
    ;

accessor
    : {_input.LT(1).getText().equals("get") || _input.LT(1).getText().equals("set")}? IDENTIFIER
    ;

propertyName
    : IDENTIFIER | PRIVATE_IDENTIFIER | BOOLEAN | NULL
    | BREAK | CASE | CATCH | CLASS | CONST | CONTINUE | DEFAULT | DELETE | DO
    | ELSE | EXPORT | EXTENDS | FINALLY | FOR | FUNCTION | IF | IMPORT | IN
    | INSTANCEOF | LET | NEW | RETURN | SUPER | SWITCH | THIS | THROW | TRY
    | TYPEOF | VAR | VOID | WHILE | WITH | YIELD | ASYNC | AWAIT | DEBUGGER
    | ENUM | STATIC | IMPLEMENTS | INTERFACE | PACKAGE | PRIVATE | PROTECTED | PUBLIC
    ;

literal
    : INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER | BIGINT
    | STRING | BOOLEAN | NULL | REGEX | templateLiteral
    ;

templateLiteral
    : TEMPLATE_LITERAL
    | TEMPLATE_HEAD expressionSequence (TEMPLATE_MIDDLE expressionSequence)* TEMPLATE_TAIL
    ;
