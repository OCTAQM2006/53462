import CalculatorVisitor from './generated/CalculatorVisitor.js';

export class CustomCalculatorVisitor extends CalculatorVisitor {

    visitProg(ctx) {
        return this.visit(ctx.comando());
    }

    visitComando(ctx) {

        const comando = ctx.nombreComando().getText();

        if (comando === "saludar") {

            const argumentos = ctx.argumento();

            if (argumentos.length > 0) {

                const nombre = argumentos[0].getText().replace('@', '');

                console.log(`
function saludar(nombre) {
    console.log("Hola", nombre);
}

saludar("${nombre}");
`);

console.log(`Hola ${nombre}`);
            }
        }

        return null;
    }
}