// Generated from c:/GIT/Git/tp-antlr/Calculator.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CalculatorParser}.
 */
public interface CalculatorListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CalculatorParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(CalculatorParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link CalculatorParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(CalculatorParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by {@link CalculatorParser#comando}.
	 * @param ctx the parse tree
	 */
	void enterComando(CalculatorParser.ComandoContext ctx);
	/**
	 * Exit a parse tree produced by {@link CalculatorParser#comando}.
	 * @param ctx the parse tree
	 */
	void exitComando(CalculatorParser.ComandoContext ctx);
	/**
	 * Enter a parse tree produced by {@link CalculatorParser#prefijoComando}.
	 * @param ctx the parse tree
	 */
	void enterPrefijoComando(CalculatorParser.PrefijoComandoContext ctx);
	/**
	 * Exit a parse tree produced by {@link CalculatorParser#prefijoComando}.
	 * @param ctx the parse tree
	 */
	void exitPrefijoComando(CalculatorParser.PrefijoComandoContext ctx);
	/**
	 * Enter a parse tree produced by {@link CalculatorParser#nombreComando}.
	 * @param ctx the parse tree
	 */
	void enterNombreComando(CalculatorParser.NombreComandoContext ctx);
	/**
	 * Exit a parse tree produced by {@link CalculatorParser#nombreComando}.
	 * @param ctx the parse tree
	 */
	void exitNombreComando(CalculatorParser.NombreComandoContext ctx);
	/**
	 * Enter a parse tree produced by {@link CalculatorParser#argumento}.
	 * @param ctx the parse tree
	 */
	void enterArgumento(CalculatorParser.ArgumentoContext ctx);
	/**
	 * Exit a parse tree produced by {@link CalculatorParser#argumento}.
	 * @param ctx the parse tree
	 */
	void exitArgumento(CalculatorParser.ArgumentoContext ctx);
}