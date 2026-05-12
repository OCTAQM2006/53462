grammar Calculator;

prog
    : comando EOF
    ;

comando
    : prefijoComando nombreComando argumento*
    ;

prefijoComando
    : EXCLAMACION
    | BARRA
    | NUMERAL
    | AMPERSAND
    ;

nombreComando
    : PALABRA
    ;

argumento
    : argumentoPosicional
    | argumentoOpcional
    ;

argumentoPosicional
    : PALABRA
    | NUMERO
    | USUARIO
    ;

argumentoOpcional
    : GUION PALABRA IGUAL PALABRA
    ;

PALABRA
    : [a-zA-Z]+
    ;

NUMERO
    : [0-9]+
    ;

USUARIO
    : '@' [a-zA-Z]+
    ;

GUION
    : '--'
    ;

IGUAL
    : '='
    ;

EXCLAMACION
    : '!'
    ;

BARRA
    : '/'
    ;

NUMERAL
    : '#'
    ;

AMPERSAND
    : '&'
    ;

WS
    : [ \t\r\n]+ -> skip
    ;