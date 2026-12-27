lexer grammar JSLexer;

tokens {
    STRING, MULTI_LINE_COMMENT,
    UNTERMINATED_STRING, UNTERMINATED_COMMENT,
    TEMPLATE_LITERAL, TEMPLATE_HEAD, TEMPLATE_MIDDLE, TEMPLATE_TAIL,
    UNTERMINATED_TEMPLATE, UNTERMINATED_TEMPLATE_SUBSTITUTION
}

@lexer::members {
    // Each ${...} substitution tracks the number of nested object/block braces.
    private final java.util.ArrayDeque<Integer> templateExprDepth = new java.util.ArrayDeque<>();
    // One flag for each open template literal (supports nested templates).
    private final java.util.ArrayDeque<Boolean> templateHadExpression = new java.util.ArrayDeque<>();

    public boolean hasOpenTemplate() {
        return !templateHadExpression.isEmpty() || !templateExprDepth.isEmpty();
    }

    // Used to distinguish a RegExp literal from the division operator.
    private Token lastTok = null;
    private Token prevTok = null; // the token before lastTok

    @Override
    public Token nextToken() {
        Token t = super.nextToken();
        if (t.getType() != SINGLE_LINE_COMMENT && t.getType() != MULTI_LINE_COMMENT) {
            prevTok = lastTok;
            lastTok = t;
        }
        return t;
    }

    private boolean regexAllowed() {
        if (lastTok == null) return true;
        // a keyword used as a property name (obj.return / 2) behaves like an identifier
        if (prevTok != null
                && (prevTok.getType() == DOT || prevTok.getType() == OPTIONAL_CHAINING)
                && lastTok.getText().matches("[a-z]+")) return false;
        switch (lastTok.getType()) {
            case IDENTIFIER: case PRIVATE_IDENTIFIER:
            case INTEGER: case FLOAT: case HEX_NUMBER: case OCTAL_NUMBER:
            case BINARY_NUMBER: case BIGINT:
            case STRING: case BOOLEAN: case NULL: case REGEX:
            case TEMPLATE_LITERAL: case TEMPLATE_TAIL:
            case THIS: case SUPER:
            case RPAREN: case RBRACK:
            case INCREMENT: case DECREMENT:
                return false;
            default:
                // TEMPLATE_HEAD and TEMPLATE_MIDDLE end immediately before an expression.
                return true;
        }
    }

    private int beginTemplateExpression() {
        boolean hadExpression = !templateHadExpression.isEmpty() && templateHadExpression.peek();
        templateExprDepth.push(0);
        if (!templateHadExpression.isEmpty()) {
            templateHadExpression.pop();
            templateHadExpression.push(true);
        }
        return hadExpression ? TEMPLATE_MIDDLE : TEMPLATE_HEAD;
    }

    private void openTemplate() {
        templateHadExpression.push(false);
        pushMode(TEMPLATE_MODE);
    }

    private void closeTemplate() {
        if (!templateHadExpression.isEmpty()) templateHadExpression.pop();
        popMode();
    }
}

SINGLE_LINE_COMMENT : '//' ~[\r\n\u2028\u2029]* -> channel(HIDDEN) ;
HASHBANG : '#!' ~[\r\n\u2028\u2029]* {_tokenStartCharIndex == 0}? -> channel(HIDDEN) ;
BLOCK_COMMENT_START : '/*' -> more, pushMode(BLOCK_COMMENT_MODE) ;

fragment REGEX_CLASS : '[' ( ~[\]\\\r\n\u2028\u2029] | '\\' ~[\r\n\u2028\u2029] )* ']' ;
fragment REGEX_FIRST : ~[*\\/[\r\n\u2028\u2029] | '\\' ~[\r\n\u2028\u2029] | REGEX_CLASS ;
fragment REGEX_CHAR  : ~[\\/[\r\n\u2028\u2029] | '\\' ~[\r\n\u2028\u2029] | REGEX_CLASS ;
REGEX              : {regexAllowed()}? '/' REGEX_FIRST REGEX_CHAR* '/' ID_PART* ;
UNTERMINATED_REGEX : {regexAllowed()}? '/' REGEX_FIRST REGEX_CHAR* ;

BREAK      : 'break';
CASE       : 'case';
CATCH      : 'catch';
CLASS      : 'class';
CONST      : 'const';
CONTINUE   : 'continue';
DEFAULT    : 'default';
DELETE     : 'delete';
DO         : 'do';
ELSE       : 'else';
EXPORT     : 'export';
EXTENDS    : 'extends';
FINALLY    : 'finally';
FOR        : 'for';
FUNCTION   : 'function';
IF         : 'if';
IMPORT     : 'import';
IN         : 'in';
INSTANCEOF : 'instanceof';
LET        : 'let';
NEW        : 'new';
RETURN     : 'return';
SUPER      : 'super';
SWITCH     : 'switch';
THIS       : 'this';
THROW      : 'throw';
TRY        : 'try';
TYPEOF     : 'typeof';
VAR        : 'var';
VOID       : 'void';
WHILE      : 'while';
WITH       : 'with';
YIELD      : 'yield';
ASYNC      : 'async';
AWAIT      : 'await';
DEBUGGER   : 'debugger';
ENUM       : 'enum';
STATIC     : 'static';
IMPLEMENTS : 'implements';
INTERFACE  : 'interface';
PACKAGE    : 'package';
PRIVATE    : 'private';
PROTECTED  : 'protected';
PUBLIC     : 'public';
BOOLEAN : 'true' | 'false' ;
NULL    : 'null' ;

fragment DIGITS     : [0-9] ( '_'? [0-9] )* ;
fragment HEX_DIGITS : [0-9a-fA-F] ( '_'? [0-9a-fA-F] )* ;
fragment OCT_DIGITS : [0-7] ( '_'? [0-7] )* ;
fragment BIN_DIGITS : [01] ( '_'? [01] )* ;
fragment EXP        : [eE] [+-]? DIGITS ;
BIGINT        : ( DIGITS | '0' [xX] HEX_DIGITS | '0' [oO] OCT_DIGITS | '0' [bB] BIN_DIGITS ) 'n' ;
HEX_NUMBER    : '0' [xX] HEX_DIGITS ;
OCTAL_NUMBER  : '0' [oO] OCT_DIGITS ;
BINARY_NUMBER : '0' [bB] BIN_DIGITS ;
FLOAT         : DIGITS '.' DIGITS? EXP? | '.' DIGITS EXP? | DIGITS EXP ;
INTEGER       : DIGITS ;
INVALID_NUMBER
    : ( DIGITS '.' DIGITS? EXP? | '.' DIGITS EXP? | DIGITS EXP? | DIGITS '_'
      | '0' [xX] HEX_DIGITS? | '0' [oO] OCT_DIGITS? | '0' [bB] BIN_DIGITS?
      | DIGITS [eE] [+-]? ) ID_PART+
    | '0' [xX] | '0' [oO] | '0' [bB]
    | DIGITS '_' | DIGITS [eE] [+-]?
    ;

SINGLE_QUOTE_START : '\'' -> more, pushMode(SINGLE_STRING_MODE) ;
DOUBLE_QUOTE_START : '"'  -> more, pushMode(DOUBLE_STRING_MODE) ;
TEMPLATE_OPEN : '`' {openTemplate();} -> more ;

PLUS        : '+';
MINUS       : '-';
MULTIPLY    : '*';
DIVIDE      : '/';
MODULO      : '%';
POWER       : '**';
INCREMENT   : '++';
DECREMENT   : '--';
ASSIGN              : '=';
PLUS_ASSIGN         : '+=';
MINUS_ASSIGN        : '-=';
MULTIPLY_ASSIGN     : '*=';
DIVIDE_ASSIGN       : '/=';
MODULO_ASSIGN       : '%=';
POWER_ASSIGN        : '**=';
LSHIFT_ASSIGN       : '<<=';
RSHIFT_ASSIGN       : '>>=';
URSHIFT_ASSIGN      : '>>>=';
BITAND_ASSIGN       : '&=';
BITOR_ASSIGN        : '|=';
BITXOR_ASSIGN       : '^=';
AND_ASSIGN          : '&&=';
OR_ASSIGN           : '||=';
NULLISH_ASSIGN      : '??=';
EQUAL            : '==';
NOT_EQUAL        : '!=';
STRICT_EQUAL     : '===';
STRICT_NOT_EQUAL : '!==';
LESS             : '<';
GREATER          : '>';
LESS_EQUAL       : '<=';
GREATER_EQUAL    : '>=';
LOGICAL_AND : '&&';
LOGICAL_OR  : '||';
LOGICAL_NOT : '!';
NULLISH     : '??';
BITWISE_AND : '&';
BITWISE_OR  : '|';
BITWISE_XOR : '^';
BITWISE_NOT : '~';
LSHIFT      : '<<';
RSHIFT      : '>>';
URSHIFT     : '>>>';
ARROW             : '=>';
ELLIPSIS          : '...';
OPTIONAL_CHAINING : '?.' {!Character.isDigit(_input.LA(1))}? ;
QUESTION          : '?';
COLON             : ':';
DOT               : '.';
COMMA             : ',';
SEMI              : ';';
LPAREN : '(';
RPAREN : ')';
LBRACK : '[';
RBRACK : ']';
LBRACE : '{';
RBRACE : '}';

fragment UNICODE_ESCAPE : '\\u' ( HEX HEX HEX HEX | '{' HEX+ '}' ) ;
fragment HEX : [0-9a-fA-F] ;
fragment ID_START : [\p{L}\p{Nl}_$] | UNICODE_ESCAPE ;
fragment ID_PART  : [\p{L}\p{Nl}\p{Mn}\p{Mc}\p{Nd}\p{Pc}$\u200C\u200D] | UNICODE_ESCAPE ;
IDENTIFIER         : ID_START ID_PART* ;
PRIVATE_IDENTIFIER : '#' ID_START ID_PART* ;

WS : [ \t\r\n\u000B\u000C\u00A0\u1680\u2000-\u200A\u202F\u205F\u3000\u2028\u2029\uFEFF]+ -> skip ;
ERROR_CHAR : . ;
mode SINGLE_STRING_MODE;
SINGLE_STRING_CLOSE : '\'' {setType(STRING); popMode();} ;
SINGLE_STRING_ESCAPE : '\\' ('\r\n' | .) -> more ;
SINGLE_STRING_DANGLING_ESCAPE : '\\' EOF {setType(UNTERMINATED_STRING); popMode();} ;
SINGLE_STRING_TEXT   : ~['\\\r\n]+ -> more ;
SINGLE_STRING_NEWLINE : ('\r\n' | [\r\n]) {setType(UNTERMINATED_STRING); popMode();} ;
SINGLE_STRING_EOF : EOF {setType(UNTERMINATED_STRING); popMode();} ;

mode DOUBLE_STRING_MODE;
DOUBLE_STRING_CLOSE : '"' {setType(STRING); popMode();} ;
DOUBLE_STRING_ESCAPE : '\\' ('\r\n' | .) -> more ;
DOUBLE_STRING_DANGLING_ESCAPE : '\\' EOF {setType(UNTERMINATED_STRING); popMode();} ;
DOUBLE_STRING_TEXT   : ~["\\\r\n]+ -> more ;
DOUBLE_STRING_NEWLINE : ('\r\n' | [\r\n]) {setType(UNTERMINATED_STRING); popMode();} ;
DOUBLE_STRING_EOF : EOF {setType(UNTERMINATED_STRING); popMode();} ;

mode BLOCK_COMMENT_MODE;
BLOCK_COMMENT_CLOSE : '*/' {setType(MULTI_LINE_COMMENT); setChannel(HIDDEN); popMode();} ;
BLOCK_COMMENT_TEXT  : . -> more ;
BLOCK_COMMENT_EOF   : EOF {setType(UNTERMINATED_COMMENT); popMode();} ;

mode TEMPLATE_MODE;
TEMPLATE_EXPR_START
    : '${' {setType(beginTemplateExpression()); pushMode(TEMPLATE_EXPR_MODE);}
    ;
TEMPLATE_CLOSE
    : '`' {setType(templateHadExpression.peek() ? TEMPLATE_TAIL : TEMPLATE_LITERAL); closeTemplate();}
    ;
TEMPLATE_ESCAPE : '\\' ('\r\n' | .) -> more ;
TEMPLATE_DANGLING_ESCAPE : '\\' EOF {setType(UNTERMINATED_TEMPLATE); closeTemplate();} ;
TEMPLATE_TEXT   : ~[`\\$]+ -> more ;
TEMPLATE_DOLLAR : '$' {_input.LA(1) != '{'}? -> more ;
TEMPLATE_EOF    : EOF {setType(UNTERMINATED_TEMPLATE); closeTemplate();} ;

mode TEMPLATE_EXPR_MODE;
EXPR_SINGLE_LINE_COMMENT : '//' ~[\r\n\u2028\u2029]* -> type(SINGLE_LINE_COMMENT), channel(HIDDEN) ;
EXPR_BLOCK_COMMENT_START : '/*' -> more, pushMode(BLOCK_COMMENT_MODE) ;
EXPR_REGEX : {regexAllowed()}? '/' REGEX_FIRST REGEX_CHAR* '/' ID_PART* -> type(REGEX) ;
EXPR_UNTERMINATED_REGEX : {regexAllowed()}? '/' REGEX_FIRST REGEX_CHAR* -> type(UNTERMINATED_REGEX) ;

EXPR_BREAK      : 'break' -> type(BREAK);
EXPR_CASE       : 'case' -> type(CASE);
EXPR_CATCH      : 'catch' -> type(CATCH);
EXPR_CLASS      : 'class' -> type(CLASS);
EXPR_CONST      : 'const' -> type(CONST);
EXPR_CONTINUE   : 'continue' -> type(CONTINUE);
EXPR_DEFAULT    : 'default' -> type(DEFAULT);
EXPR_DELETE     : 'delete' -> type(DELETE);
EXPR_DO         : 'do' -> type(DO);
EXPR_ELSE       : 'else' -> type(ELSE);
EXPR_EXPORT     : 'export' -> type(EXPORT);
EXPR_EXTENDS    : 'extends' -> type(EXTENDS);
EXPR_FINALLY    : 'finally' -> type(FINALLY);
EXPR_FOR        : 'for' -> type(FOR);
EXPR_FUNCTION   : 'function' -> type(FUNCTION);
EXPR_IF         : 'if' -> type(IF);
EXPR_IMPORT     : 'import' -> type(IMPORT);
EXPR_IN         : 'in' -> type(IN);
EXPR_INSTANCEOF : 'instanceof' -> type(INSTANCEOF);
EXPR_LET        : 'let' -> type(LET);
EXPR_NEW        : 'new' -> type(NEW);
EXPR_RETURN     : 'return' -> type(RETURN);
EXPR_SUPER      : 'super' -> type(SUPER);
EXPR_SWITCH     : 'switch' -> type(SWITCH);
EXPR_THIS       : 'this' -> type(THIS);
EXPR_THROW      : 'throw' -> type(THROW);
EXPR_TRY        : 'try' -> type(TRY);
EXPR_TYPEOF     : 'typeof' -> type(TYPEOF);
EXPR_VAR        : 'var' -> type(VAR);
EXPR_VOID       : 'void' -> type(VOID);
EXPR_WHILE      : 'while' -> type(WHILE);
EXPR_WITH       : 'with' -> type(WITH);
EXPR_YIELD      : 'yield' -> type(YIELD);
EXPR_ASYNC      : 'async' -> type(ASYNC);
EXPR_AWAIT      : 'await' -> type(AWAIT);
EXPR_DEBUGGER   : 'debugger' -> type(DEBUGGER);
EXPR_ENUM       : 'enum' -> type(ENUM);
EXPR_STATIC     : 'static' -> type(STATIC);
EXPR_IMPLEMENT  : 'implements' -> type(IMPLEMENTS);
EXPR_INTERFACE  : 'interface' -> type(INTERFACE);
EXPR_PACKAGE    : 'package' -> type(PACKAGE);
EXPR_PRIVATE    : 'private' -> type(PRIVATE);
EXPR_PROTECTED  : 'protected' -> type(PROTECTED);
EXPR_PUBLIC     : 'public' -> type(PUBLIC);
EXPR_BOOLEAN    : ('true' | 'false') -> type(BOOLEAN);
EXPR_NULL       : 'null' -> type(NULL);

EXPR_BIGINT        : ( DIGITS | '0' [xX] HEX_DIGITS | '0' [oO] OCT_DIGITS | '0' [bB] BIN_DIGITS ) 'n' -> type(BIGINT);
EXPR_HEX_NUMBER    : '0' [xX] HEX_DIGITS -> type(HEX_NUMBER);
EXPR_OCTAL_NUMBER  : '0' [oO] OCT_DIGITS -> type(OCTAL_NUMBER);
EXPR_BINARY_NUMBER : '0' [bB] BIN_DIGITS -> type(BINARY_NUMBER);
EXPR_FLOAT         : (DIGITS '.' DIGITS? EXP? | '.' DIGITS EXP? | DIGITS EXP) -> type(FLOAT);
EXPR_INTEGER       : DIGITS -> type(INTEGER);
EXPR_INVALID_NUMBER
    : (
        ( DIGITS '.' DIGITS? EXP?
        | '.' DIGITS EXP?
        | DIGITS EXP?
        | DIGITS '_'
        | '0' [xX] HEX_DIGITS?
        | '0' [oO] OCT_DIGITS?
        | '0' [bB] BIN_DIGITS?
        | DIGITS [eE] [+-]?
        ) ID_PART+
        | '0' [xX]
        | '0' [oO]
        | '0' [bB]
        | DIGITS '_'
        | DIGITS [eE] [+-]?
      ) -> type(INVALID_NUMBER)
    ;

EXPR_SINGLE_QUOTE_START : '\'' -> more, pushMode(SINGLE_STRING_MODE) ;
EXPR_DOUBLE_QUOTE_START : '"'  -> more, pushMode(DOUBLE_STRING_MODE) ;
EXPR_TEMPLATE_OPEN : '`' {openTemplate();} -> more ;

EXPR_POWER_ASSIGN  : '**=' -> type(POWER_ASSIGN);
EXPR_URSHIFT_ASSIGN: '>>>=' -> type(URSHIFT_ASSIGN);
EXPR_LSHIFT_ASSIGN : '<<=' -> type(LSHIFT_ASSIGN);
EXPR_RSHIFT_ASSIGN : '>>=' -> type(RSHIFT_ASSIGN);
EXPR_STRICT_EQUAL  : '===' -> type(STRICT_EQUAL);
EXPR_STRICT_NE     : '!==' -> type(STRICT_NOT_EQUAL);
EXPR_AND_ASSIGN    : '&&=' -> type(AND_ASSIGN);
EXPR_OR_ASSIGN     : '||=' -> type(OR_ASSIGN);
EXPR_NULLISH_ASSIGN: '??=' -> type(NULLISH_ASSIGN);
EXPR_ELLIPSIS      : '...' -> type(ELLIPSIS);
EXPR_OPTIONAL_CHAIN: '?.' {!Character.isDigit(_input.LA(1))}? -> type(OPTIONAL_CHAINING);
EXPR_PLUS_ASSIGN   : '+=' -> type(PLUS_ASSIGN);
EXPR_MINUS_ASSIGN  : '-=' -> type(MINUS_ASSIGN);
EXPR_MULT_ASSIGN   : '*=' -> type(MULTIPLY_ASSIGN);
EXPR_DIV_ASSIGN    : '/=' -> type(DIVIDE_ASSIGN);
EXPR_MOD_ASSIGN    : '%=' -> type(MODULO_ASSIGN);
EXPR_BITAND_ASSIGN : '&=' -> type(BITAND_ASSIGN);
EXPR_BITOR_ASSIGN  : '|=' -> type(BITOR_ASSIGN);
EXPR_BITXOR_ASSIGN : '^=' -> type(BITXOR_ASSIGN);
EXPR_EQUAL         : '==' -> type(EQUAL);
EXPR_NOT_EQUAL     : '!=' -> type(NOT_EQUAL);
EXPR_LESS_EQUAL    : '<=' -> type(LESS_EQUAL);
EXPR_GREATER_EQUAL : '>=' -> type(GREATER_EQUAL);
EXPR_LOGICAL_AND   : '&&' -> type(LOGICAL_AND);
EXPR_LOGICAL_OR    : '||' -> type(LOGICAL_OR);
EXPR_NULLISH       : '??' -> type(NULLISH);
EXPR_POWER         : '**' -> type(POWER);
EXPR_INCREMENT     : '++' -> type(INCREMENT);
EXPR_DECREMENT     : '--' -> type(DECREMENT);
EXPR_LSHIFT        : '<<' -> type(LSHIFT);
EXPR_RSHIFT        : '>>' -> type(RSHIFT);
EXPR_URSHIFT       : '>>>' -> type(URSHIFT);
EXPR_ARROW         : '=>' -> type(ARROW);
EXPR_PLUS          : '+' -> type(PLUS);
EXPR_MINUS         : '-' -> type(MINUS);
EXPR_MULTIPLY      : '*' -> type(MULTIPLY);
EXPR_DIVIDE        : '/' -> type(DIVIDE);
EXPR_MODULO        : '%' -> type(MODULO);
EXPR_ASSIGN        : '=' -> type(ASSIGN);
EXPR_LESS          : '<' -> type(LESS);
EXPR_GREATER       : '>' -> type(GREATER);
EXPR_LOGICAL_NOT   : '!' -> type(LOGICAL_NOT);
EXPR_BITWISE_AND   : '&' -> type(BITWISE_AND);
EXPR_BITWISE_OR    : '|' -> type(BITWISE_OR);
EXPR_BITWISE_XOR   : '^' -> type(BITWISE_XOR);
EXPR_BITWISE_NOT   : '~' -> type(BITWISE_NOT);
EXPR_QUESTION      : '?' -> type(QUESTION);
EXPR_COLON         : ':' -> type(COLON);
EXPR_DOT           : '.' -> type(DOT);
EXPR_COMMA         : ',' -> type(COMMA);
EXPR_SEMI          : ';' -> type(SEMI);
EXPR_LPAREN        : '(' -> type(LPAREN);
EXPR_RPAREN        : ')' -> type(RPAREN);
EXPR_LBRACK        : '[' -> type(LBRACK);
EXPR_RBRACK        : ']' -> type(RBRACK);
EXPR_LBRACE        : '{' {templateExprDepth.push(templateExprDepth.pop() + 1); setType(LBRACE);} ;
EXPR_RBRACE
    : '}' {
        if (!templateExprDepth.isEmpty() && templateExprDepth.peek() == 0) {
            templateExprDepth.pop();
            popMode();
            more(); // include this closing } in the next template segment
        } else {
            templateExprDepth.push(templateExprDepth.pop() - 1);
            setType(RBRACE);
        }
      }
    ;

EXPR_PRIVATE_IDENTIFIER : '#' ID_START ID_PART* -> type(PRIVATE_IDENTIFIER);
EXPR_IDENTIFIER         : ID_START ID_PART* -> type(IDENTIFIER);
EXPR_WS : [ \t\r\n\u000B\u000C\u00A0\u1680\u2000-\u200A\u202F\u205F\u3000\u2028\u2029\uFEFF]+ -> skip ;
EXPR_ERROR_CHAR : . -> type(ERROR_CHAR) ;
