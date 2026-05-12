import antlr4 from 'antlr4';
import CalculatorLexer from './generated/CalculatorLexer.js';
import CalculatorParser from './generated/CalculatorParser.js';
import { CustomCalculatorVisitor } from './CustomCalculatorVisitor.js';
import fs from 'fs';

let hayErrores = false;

const input = fs.readFileSync('input.txt', 'utf8');

const chars = new antlr4.InputStream(input);

const lexer = new CalculatorLexer(chars);

lexer.removeErrorListeners();

lexer.addErrorListener({
    syntaxError(recognizer, offendingSymbol, line, column, msg) {

        hayErrores = true;

        console.log(
            `Error léxico en línea ${line}, columna ${column}: símbolo no reconocido`
        );
    }
});

const tokens = new antlr4.CommonTokenStream(lexer);

const parser = new CalculatorParser(tokens);

parser.removeErrorListeners();

parser.addErrorListener({
    syntaxError(recognizer, offendingSymbol, line, column, msg) {

        hayErrores = true;

        console.log(
            `Error sintáctico en línea ${line}, columna ${column}: ${msg}`
        );
    }
});

parser.buildParseTrees = true;

const tree = parser.prog();

if (!hayErrores) {

console.log("Entrada válida");

console.log("\nÁrbol sintáctico:");
console.log(tree.toStringTree(parser.ruleNames));

console.log("\nTabla de Tokens:");

tokens.fill();

tokens.tokens.forEach(token => {
    if (token.type !== -1) {
        console.log(
            `Lexema: ${token.text} -> Token: ${parser.symbolicNames[token.type]}`
        );
    }
});

console.log("\nInterpretación:");

const visitor = new CustomCalculatorVisitor();

visitor.visit(tree);
}