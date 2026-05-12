// Generated from Calculator.g4 by ANTLR 4.13.2
// jshint ignore: start
import antlr4 from 'antlr4';


const serializedATN = [4,0,10,57,6,-1,2,0,7,0,2,1,7,1,2,2,7,2,2,3,7,3,2,
4,7,4,2,5,7,5,2,6,7,6,2,7,7,7,2,8,7,8,2,9,7,9,1,0,4,0,23,8,0,11,0,12,0,24,
1,1,4,1,28,8,1,11,1,12,1,29,1,2,1,2,4,2,34,8,2,11,2,12,2,35,1,3,1,3,1,3,
1,4,1,4,1,5,1,5,1,6,1,6,1,7,1,7,1,8,1,8,1,9,4,9,52,8,9,11,9,12,9,53,1,9,
1,9,0,0,10,1,1,3,2,5,3,7,4,9,5,11,6,13,7,15,8,17,9,19,10,1,0,3,2,0,65,90,
97,122,1,0,48,57,3,0,9,10,13,13,32,32,60,0,1,1,0,0,0,0,3,1,0,0,0,0,5,1,0,
0,0,0,7,1,0,0,0,0,9,1,0,0,0,0,11,1,0,0,0,0,13,1,0,0,0,0,15,1,0,0,0,0,17,
1,0,0,0,0,19,1,0,0,0,1,22,1,0,0,0,3,27,1,0,0,0,5,31,1,0,0,0,7,37,1,0,0,0,
9,40,1,0,0,0,11,42,1,0,0,0,13,44,1,0,0,0,15,46,1,0,0,0,17,48,1,0,0,0,19,
51,1,0,0,0,21,23,7,0,0,0,22,21,1,0,0,0,23,24,1,0,0,0,24,22,1,0,0,0,24,25,
1,0,0,0,25,2,1,0,0,0,26,28,7,1,0,0,27,26,1,0,0,0,28,29,1,0,0,0,29,27,1,0,
0,0,29,30,1,0,0,0,30,4,1,0,0,0,31,33,5,64,0,0,32,34,7,0,0,0,33,32,1,0,0,
0,34,35,1,0,0,0,35,33,1,0,0,0,35,36,1,0,0,0,36,6,1,0,0,0,37,38,5,45,0,0,
38,39,5,45,0,0,39,8,1,0,0,0,40,41,5,61,0,0,41,10,1,0,0,0,42,43,5,33,0,0,
43,12,1,0,0,0,44,45,5,47,0,0,45,14,1,0,0,0,46,47,5,35,0,0,47,16,1,0,0,0,
48,49,5,38,0,0,49,18,1,0,0,0,50,52,7,2,0,0,51,50,1,0,0,0,52,53,1,0,0,0,53,
51,1,0,0,0,53,54,1,0,0,0,54,55,1,0,0,0,55,56,6,9,0,0,56,20,1,0,0,0,5,0,24,
29,35,53,1,6,0,0];


const atn = new antlr4.atn.ATNDeserializer().deserialize(serializedATN);

const decisionsToDFA = atn.decisionToState.map( (ds, index) => new antlr4.dfa.DFA(ds, index) );

export default class CalculatorLexer extends antlr4.Lexer {

    static grammarFileName = "Calculator.g4";
    static channelNames = [ "DEFAULT_TOKEN_CHANNEL", "HIDDEN" ];
	static modeNames = [ "DEFAULT_MODE" ];
	static literalNames = [ null, null, null, null, "'--'", "'='", "'!'", "'/'", 
                         "'#'", "'&'" ];
	static symbolicNames = [ null, "PALABRA", "NUMERO", "USUARIO", "GUION", 
                          "IGUAL", "EXCLAMACION", "BARRA", "NUMERAL", "AMPERSAND", 
                          "WS" ];
	static ruleNames = [ "PALABRA", "NUMERO", "USUARIO", "GUION", "IGUAL", 
                      "EXCLAMACION", "BARRA", "NUMERAL", "AMPERSAND", "WS" ];

    constructor(input) {
        super(input)
        this._interp = new antlr4.atn.LexerATNSimulator(this, atn, decisionsToDFA, new antlr4.atn.PredictionContextCache());
    }
}

CalculatorLexer.EOF = antlr4.Token.EOF;
CalculatorLexer.PALABRA = 1;
CalculatorLexer.NUMERO = 2;
CalculatorLexer.USUARIO = 3;
CalculatorLexer.GUION = 4;
CalculatorLexer.IGUAL = 5;
CalculatorLexer.EXCLAMACION = 6;
CalculatorLexer.BARRA = 7;
CalculatorLexer.NUMERAL = 8;
CalculatorLexer.AMPERSAND = 9;
CalculatorLexer.WS = 10;



