// Generated from c:/GIT/Git/tp-antlr/Calculator.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class CalculatorParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		PALABRA=1, NUMERO=2, USUARIO=3, GUION=4, IGUAL=5, EXCLAMACION=6, BARRA=7, 
		NUMERAL=8, AMPERSAND=9, WS=10;
	public static final int
		RULE_prog = 0, RULE_comando = 1, RULE_prefijoComando = 2, RULE_nombreComando = 3, 
		RULE_argumento = 4, RULE_argumentoPosicional = 5, RULE_argumentoOpcional = 6;
	private static String[] makeRuleNames() {
		return new String[] {
			"prog", "comando", "prefijoComando", "nombreComando", "argumento", "argumentoPosicional", 
			"argumentoOpcional"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, null, "'--'", "'='", "'!'", "'/'", "'#'", "'&'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "PALABRA", "NUMERO", "USUARIO", "GUION", "IGUAL", "EXCLAMACION", 
			"BARRA", "NUMERAL", "AMPERSAND", "WS"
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
	public String getGrammarFileName() { return "Calculator.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public CalculatorParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgContext extends ParserRuleContext {
		public ComandoContext comando() {
			return getRuleContext(ComandoContext.class,0);
		}
		public TerminalNode EOF() { return getToken(CalculatorParser.EOF, 0); }
		public ProgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prog; }
	}

	public final ProgContext prog() throws RecognitionException {
		ProgContext _localctx = new ProgContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_prog);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(14);
			comando();
			setState(15);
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
	public static class ComandoContext extends ParserRuleContext {
		public PrefijoComandoContext prefijoComando() {
			return getRuleContext(PrefijoComandoContext.class,0);
		}
		public NombreComandoContext nombreComando() {
			return getRuleContext(NombreComandoContext.class,0);
		}
		public List<ArgumentoContext> argumento() {
			return getRuleContexts(ArgumentoContext.class);
		}
		public ArgumentoContext argumento(int i) {
			return getRuleContext(ArgumentoContext.class,i);
		}
		public ComandoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comando; }
	}

	public final ComandoContext comando() throws RecognitionException {
		ComandoContext _localctx = new ComandoContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_comando);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(17);
			prefijoComando();
			setState(18);
			nombreComando();
			setState(22);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 30L) != 0)) {
				{
				{
				setState(19);
				argumento();
				}
				}
				setState(24);
				_errHandler.sync(this);
				_la = _input.LA(1);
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
	public static class PrefijoComandoContext extends ParserRuleContext {
		public TerminalNode EXCLAMACION() { return getToken(CalculatorParser.EXCLAMACION, 0); }
		public TerminalNode BARRA() { return getToken(CalculatorParser.BARRA, 0); }
		public TerminalNode NUMERAL() { return getToken(CalculatorParser.NUMERAL, 0); }
		public TerminalNode AMPERSAND() { return getToken(CalculatorParser.AMPERSAND, 0); }
		public PrefijoComandoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prefijoComando; }
	}

	public final PrefijoComandoContext prefijoComando() throws RecognitionException {
		PrefijoComandoContext _localctx = new PrefijoComandoContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_prefijoComando);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(25);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 960L) != 0)) ) {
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
	public static class NombreComandoContext extends ParserRuleContext {
		public TerminalNode PALABRA() { return getToken(CalculatorParser.PALABRA, 0); }
		public NombreComandoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_nombreComando; }
	}

	public final NombreComandoContext nombreComando() throws RecognitionException {
		NombreComandoContext _localctx = new NombreComandoContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_nombreComando);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(27);
			match(PALABRA);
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
	public static class ArgumentoContext extends ParserRuleContext {
		public ArgumentoPosicionalContext argumentoPosicional() {
			return getRuleContext(ArgumentoPosicionalContext.class,0);
		}
		public ArgumentoOpcionalContext argumentoOpcional() {
			return getRuleContext(ArgumentoOpcionalContext.class,0);
		}
		public ArgumentoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argumento; }
	}

	public final ArgumentoContext argumento() throws RecognitionException {
		ArgumentoContext _localctx = new ArgumentoContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_argumento);
		try {
			setState(31);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PALABRA:
			case NUMERO:
			case USUARIO:
				enterOuterAlt(_localctx, 1);
				{
				setState(29);
				argumentoPosicional();
				}
				break;
			case GUION:
				enterOuterAlt(_localctx, 2);
				{
				setState(30);
				argumentoOpcional();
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
	public static class ArgumentoPosicionalContext extends ParserRuleContext {
		public TerminalNode PALABRA() { return getToken(CalculatorParser.PALABRA, 0); }
		public TerminalNode NUMERO() { return getToken(CalculatorParser.NUMERO, 0); }
		public TerminalNode USUARIO() { return getToken(CalculatorParser.USUARIO, 0); }
		public ArgumentoPosicionalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argumentoPosicional; }
	}

	public final ArgumentoPosicionalContext argumentoPosicional() throws RecognitionException {
		ArgumentoPosicionalContext _localctx = new ArgumentoPosicionalContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_argumentoPosicional);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(33);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 14L) != 0)) ) {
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
	public static class ArgumentoOpcionalContext extends ParserRuleContext {
		public TerminalNode GUION() { return getToken(CalculatorParser.GUION, 0); }
		public List<TerminalNode> PALABRA() { return getTokens(CalculatorParser.PALABRA); }
		public TerminalNode PALABRA(int i) {
			return getToken(CalculatorParser.PALABRA, i);
		}
		public TerminalNode IGUAL() { return getToken(CalculatorParser.IGUAL, 0); }
		public ArgumentoOpcionalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argumentoOpcional; }
	}

	public final ArgumentoOpcionalContext argumentoOpcional() throws RecognitionException {
		ArgumentoOpcionalContext _localctx = new ArgumentoOpcionalContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_argumentoOpcional);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(35);
			match(GUION);
			setState(36);
			match(PALABRA);
			setState(37);
			match(IGUAL);
			setState(38);
			match(PALABRA);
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

	public static final String _serializedATN =
		"\u0004\u0001\n)\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001\u0015\b\u0001\n"+
		"\u0001\f\u0001\u0018\t\u0001\u0001\u0002\u0001\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0001\u0004\u0003\u0004 \b\u0004\u0001\u0005\u0001"+
		"\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0000\u0000\u0007\u0000\u0002\u0004\u0006\b\n\f\u0000\u0002\u0001"+
		"\u0000\u0006\t\u0001\u0000\u0001\u0003#\u0000\u000e\u0001\u0000\u0000"+
		"\u0000\u0002\u0011\u0001\u0000\u0000\u0000\u0004\u0019\u0001\u0000\u0000"+
		"\u0000\u0006\u001b\u0001\u0000\u0000\u0000\b\u001f\u0001\u0000\u0000\u0000"+
		"\n!\u0001\u0000\u0000\u0000\f#\u0001\u0000\u0000\u0000\u000e\u000f\u0003"+
		"\u0002\u0001\u0000\u000f\u0010\u0005\u0000\u0000\u0001\u0010\u0001\u0001"+
		"\u0000\u0000\u0000\u0011\u0012\u0003\u0004\u0002\u0000\u0012\u0016\u0003"+
		"\u0006\u0003\u0000\u0013\u0015\u0003\b\u0004\u0000\u0014\u0013\u0001\u0000"+
		"\u0000\u0000\u0015\u0018\u0001\u0000\u0000\u0000\u0016\u0014\u0001\u0000"+
		"\u0000\u0000\u0016\u0017\u0001\u0000\u0000\u0000\u0017\u0003\u0001\u0000"+
		"\u0000\u0000\u0018\u0016\u0001\u0000\u0000\u0000\u0019\u001a\u0007\u0000"+
		"\u0000\u0000\u001a\u0005\u0001\u0000\u0000\u0000\u001b\u001c\u0005\u0001"+
		"\u0000\u0000\u001c\u0007\u0001\u0000\u0000\u0000\u001d \u0003\n\u0005"+
		"\u0000\u001e \u0003\f\u0006\u0000\u001f\u001d\u0001\u0000\u0000\u0000"+
		"\u001f\u001e\u0001\u0000\u0000\u0000 \t\u0001\u0000\u0000\u0000!\"\u0007"+
		"\u0001\u0000\u0000\"\u000b\u0001\u0000\u0000\u0000#$\u0005\u0004\u0000"+
		"\u0000$%\u0005\u0001\u0000\u0000%&\u0005\u0005\u0000\u0000&\'\u0005\u0001"+
		"\u0000\u0000\'\r\u0001\u0000\u0000\u0000\u0002\u0016\u001f";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}