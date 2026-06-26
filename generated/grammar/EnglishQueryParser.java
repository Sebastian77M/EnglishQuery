// Generated from grammar/EnglishQuery.g4 by ANTLR 4.13.1

package generated;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class EnglishQueryParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		LIST=1, COUNT=2, AVERAGE=3, FOR=4, TOP=5, LOWEST=6, THE=7, ALL=8, OF=9, 
		WHO=10, THAT=11, WHOSE=12, ARE=13, IS=14, WITH=15, IN=16, ON=17, MAJORING=18, 
		AND=19, NOT=20, YOUNG=21, HONOR=22, ROLL=23, FAILING=24, HIGH=25, CREDIT=26, 
		LOAD=27, CS=28, COMPUTER=29, SCIENCE=30, ABOVE=31, BELOW=32, GREATER=33, 
		LESS=34, EQUAL=35, THAN=36, TO=37, STUDENTS=38, COURSES=39, COMMA=40, 
		FLOAT=41, INT=42, IDENTIFIER=43, WS=44;
	public static final int
		RULE_query = 0, RULE_intent = 1, RULE_projection = 2, RULE_fieldList = 3, 
		RULE_request = 4, RULE_prefixDescriptor = 5, RULE_postEntityPhrase = 6, 
		RULE_whoArePhrase = 7, RULE_thatArePhrase = 8, RULE_onPhrase = 9, RULE_inPhrase = 10, 
		RULE_majoringPhrase = 11, RULE_withPhrase = 12, RULE_whosePhrase = 13, 
		RULE_descriptorSequence = 14, RULE_descriptor = 15, RULE_negatedConcept = 16, 
		RULE_concept = 17, RULE_qualifier = 18, RULE_comparisonPhrase = 19, RULE_comparator = 20, 
		RULE_number = 21, RULE_beVerb = 22, RULE_entity = 23, RULE_determiner = 24;
	private static String[] makeRuleNames() {
		return new String[] {
			"query", "intent", "projection", "fieldList", "request", "prefixDescriptor", 
			"postEntityPhrase", "whoArePhrase", "thatArePhrase", "onPhrase", "inPhrase", 
			"majoringPhrase", "withPhrase", "whosePhrase", "descriptorSequence", 
			"descriptor", "negatedConcept", "concept", "qualifier", "comparisonPhrase", 
			"comparator", "number", "beVerb", "entity", "determiner"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'list'", "'count'", "'average'", "'for'", "'top'", "'lowest'", 
			"'the'", "'all'", "'of'", "'who'", "'that'", "'whose'", "'are'", "'is'", 
			"'with'", "'in'", "'on'", "'majoring'", "'and'", "'not'", "'young'", 
			"'honor'", "'roll'", "'failing'", "'high'", "'credit'", "'load'", "'cs'", 
			"'computer'", "'science'", "'above'", "'below'", "'greater'", "'less'", 
			"'equal'", "'than'", "'to'", "'students'", "'courses'", "','"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "LIST", "COUNT", "AVERAGE", "FOR", "TOP", "LOWEST", "THE", "ALL", 
			"OF", "WHO", "THAT", "WHOSE", "ARE", "IS", "WITH", "IN", "ON", "MAJORING", 
			"AND", "NOT", "YOUNG", "HONOR", "ROLL", "FAILING", "HIGH", "CREDIT", 
			"LOAD", "CS", "COMPUTER", "SCIENCE", "ABOVE", "BELOW", "GREATER", "LESS", 
			"EQUAL", "THAN", "TO", "STUDENTS", "COURSES", "COMMA", "FLOAT", "INT", 
			"IDENTIFIER", "WS"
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
	public String getGrammarFileName() { return "EnglishQuery.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public EnglishQueryParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class QueryContext extends ParserRuleContext {
		public IntentContext intent() {
			return getRuleContext(IntentContext.class,0);
		}
		public RequestContext request() {
			return getRuleContext(RequestContext.class,0);
		}
		public TerminalNode EOF() { return getToken(EnglishQueryParser.EOF, 0); }
		public ProjectionContext projection() {
			return getRuleContext(ProjectionContext.class,0);
		}
		public QueryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_query; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterQuery(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitQuery(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitQuery(this);
			else return visitor.visitChildren(this);
		}
	}

	public final QueryContext query() throws RecognitionException {
		QueryContext _localctx = new QueryContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_query);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(50);
			intent();
			setState(52);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(51);
				projection();
				}
			}

			setState(54);
			request();
			setState(55);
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
	public static class IntentContext extends ParserRuleContext {
		public Token field;
		public TerminalNode LIST() { return getToken(EnglishQueryParser.LIST, 0); }
		public DeterminerContext determiner() {
			return getRuleContext(DeterminerContext.class,0);
		}
		public TerminalNode COUNT() { return getToken(EnglishQueryParser.COUNT, 0); }
		public TerminalNode AVERAGE() { return getToken(EnglishQueryParser.AVERAGE, 0); }
		public TerminalNode FOR() { return getToken(EnglishQueryParser.FOR, 0); }
		public TerminalNode IDENTIFIER() { return getToken(EnglishQueryParser.IDENTIFIER, 0); }
		public TerminalNode TOP() { return getToken(EnglishQueryParser.TOP, 0); }
		public TerminalNode LOWEST() { return getToken(EnglishQueryParser.LOWEST, 0); }
		public IntentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_intent; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterIntent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitIntent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitIntent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IntentContext intent() throws RecognitionException {
		IntentContext _localctx = new IntentContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_intent);
		int _la;
		try {
			setState(73);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LIST:
				enterOuterAlt(_localctx, 1);
				{
				setState(57);
				match(LIST);
				setState(59);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==THE || _la==ALL) {
					{
					setState(58);
					determiner();
					}
				}

				}
				break;
			case COUNT:
				enterOuterAlt(_localctx, 2);
				{
				setState(61);
				match(COUNT);
				setState(63);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==THE || _la==ALL) {
					{
					setState(62);
					determiner();
					}
				}

				}
				break;
			case AVERAGE:
				enterOuterAlt(_localctx, 3);
				{
				setState(65);
				match(AVERAGE);
				setState(66);
				((IntentContext)_localctx).field = match(IDENTIFIER);
				setState(67);
				match(FOR);
				setState(69);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==THE || _la==ALL) {
					{
					setState(68);
					determiner();
					}
				}

				}
				break;
			case TOP:
				enterOuterAlt(_localctx, 4);
				{
				setState(71);
				match(TOP);
				}
				break;
			case LOWEST:
				enterOuterAlt(_localctx, 5);
				{
				setState(72);
				match(LOWEST);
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
	public static class ProjectionContext extends ParserRuleContext {
		public FieldListContext fieldList() {
			return getRuleContext(FieldListContext.class,0);
		}
		public TerminalNode OF() { return getToken(EnglishQueryParser.OF, 0); }
		public ProjectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_projection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterProjection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitProjection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitProjection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProjectionContext projection() throws RecognitionException {
		ProjectionContext _localctx = new ProjectionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_projection);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(75);
			fieldList();
			setState(76);
			match(OF);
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
	public static class FieldListContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(EnglishQueryParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(EnglishQueryParser.IDENTIFIER, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(EnglishQueryParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(EnglishQueryParser.COMMA, i);
		}
		public FieldListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fieldList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterFieldList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitFieldList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitFieldList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FieldListContext fieldList() throws RecognitionException {
		FieldListContext _localctx = new FieldListContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_fieldList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(78);
			match(IDENTIFIER);
			setState(83);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(79);
				match(COMMA);
				setState(80);
				match(IDENTIFIER);
				}
				}
				setState(85);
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
	public static class RequestContext extends ParserRuleContext {
		public EntityContext entity() {
			return getRuleContext(EntityContext.class,0);
		}
		public List<PostEntityPhraseContext> postEntityPhrase() {
			return getRuleContexts(PostEntityPhraseContext.class);
		}
		public PostEntityPhraseContext postEntityPhrase(int i) {
			return getRuleContext(PostEntityPhraseContext.class,i);
		}
		public List<PrefixDescriptorContext> prefixDescriptor() {
			return getRuleContexts(PrefixDescriptorContext.class);
		}
		public PrefixDescriptorContext prefixDescriptor(int i) {
			return getRuleContext(PrefixDescriptorContext.class,i);
		}
		public RequestContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_request; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterRequest(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitRequest(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitRequest(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RequestContext request() throws RecognitionException {
		RequestContext _localctx = new RequestContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_request);
		int _la;
		try {
			setState(105);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STUDENTS:
			case COURSES:
				enterOuterAlt(_localctx, 1);
				{
				setState(86);
				entity();
				setState(90);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 498688L) != 0)) {
					{
					{
					setState(87);
					postEntityPhrase();
					}
					}
					setState(92);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case YOUNG:
			case HONOR:
			case FAILING:
			case HIGH:
			case CS:
			case COMPUTER:
				enterOuterAlt(_localctx, 2);
				{
				setState(94); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(93);
					prefixDescriptor();
					}
					}
					setState(96); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 861929472L) != 0) );
				setState(98);
				entity();
				setState(102);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 498688L) != 0)) {
					{
					{
					setState(99);
					postEntityPhrase();
					}
					}
					setState(104);
					_errHandler.sync(this);
					_la = _input.LA(1);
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
	public static class PrefixDescriptorContext extends ParserRuleContext {
		public ConceptContext concept() {
			return getRuleContext(ConceptContext.class,0);
		}
		public QualifierContext qualifier() {
			return getRuleContext(QualifierContext.class,0);
		}
		public PrefixDescriptorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prefixDescriptor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterPrefixDescriptor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitPrefixDescriptor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitPrefixDescriptor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrefixDescriptorContext prefixDescriptor() throws RecognitionException {
		PrefixDescriptorContext _localctx = new PrefixDescriptorContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_prefixDescriptor);
		try {
			setState(109);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case YOUNG:
			case HONOR:
			case FAILING:
			case HIGH:
				enterOuterAlt(_localctx, 1);
				{
				setState(107);
				concept();
				}
				break;
			case CS:
			case COMPUTER:
				enterOuterAlt(_localctx, 2);
				{
				setState(108);
				qualifier();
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
	public static class PostEntityPhraseContext extends ParserRuleContext {
		public WhoArePhraseContext whoArePhrase() {
			return getRuleContext(WhoArePhraseContext.class,0);
		}
		public ThatArePhraseContext thatArePhrase() {
			return getRuleContext(ThatArePhraseContext.class,0);
		}
		public OnPhraseContext onPhrase() {
			return getRuleContext(OnPhraseContext.class,0);
		}
		public InPhraseContext inPhrase() {
			return getRuleContext(InPhraseContext.class,0);
		}
		public MajoringPhraseContext majoringPhrase() {
			return getRuleContext(MajoringPhraseContext.class,0);
		}
		public WithPhraseContext withPhrase() {
			return getRuleContext(WithPhraseContext.class,0);
		}
		public WhosePhraseContext whosePhrase() {
			return getRuleContext(WhosePhraseContext.class,0);
		}
		public PostEntityPhraseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_postEntityPhrase; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterPostEntityPhrase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitPostEntityPhrase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitPostEntityPhrase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PostEntityPhraseContext postEntityPhrase() throws RecognitionException {
		PostEntityPhraseContext _localctx = new PostEntityPhraseContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_postEntityPhrase);
		try {
			setState(118);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case WHO:
				enterOuterAlt(_localctx, 1);
				{
				setState(111);
				whoArePhrase();
				}
				break;
			case THAT:
				enterOuterAlt(_localctx, 2);
				{
				setState(112);
				thatArePhrase();
				}
				break;
			case ON:
				enterOuterAlt(_localctx, 3);
				{
				setState(113);
				onPhrase();
				}
				break;
			case IN:
				enterOuterAlt(_localctx, 4);
				{
				setState(114);
				inPhrase();
				}
				break;
			case MAJORING:
				enterOuterAlt(_localctx, 5);
				{
				setState(115);
				majoringPhrase();
				}
				break;
			case WITH:
				enterOuterAlt(_localctx, 6);
				{
				setState(116);
				withPhrase();
				}
				break;
			case WHOSE:
				enterOuterAlt(_localctx, 7);
				{
				setState(117);
				whosePhrase();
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
	public static class WhoArePhraseContext extends ParserRuleContext {
		public TerminalNode WHO() { return getToken(EnglishQueryParser.WHO, 0); }
		public TerminalNode ARE() { return getToken(EnglishQueryParser.ARE, 0); }
		public DescriptorSequenceContext descriptorSequence() {
			return getRuleContext(DescriptorSequenceContext.class,0);
		}
		public WhoArePhraseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whoArePhrase; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterWhoArePhrase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitWhoArePhrase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitWhoArePhrase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhoArePhraseContext whoArePhrase() throws RecognitionException {
		WhoArePhraseContext _localctx = new WhoArePhraseContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_whoArePhrase);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(120);
			match(WHO);
			setState(121);
			match(ARE);
			setState(122);
			descriptorSequence();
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
	public static class ThatArePhraseContext extends ParserRuleContext {
		public TerminalNode THAT() { return getToken(EnglishQueryParser.THAT, 0); }
		public TerminalNode ARE() { return getToken(EnglishQueryParser.ARE, 0); }
		public DescriptorSequenceContext descriptorSequence() {
			return getRuleContext(DescriptorSequenceContext.class,0);
		}
		public ThatArePhraseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_thatArePhrase; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterThatArePhrase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitThatArePhrase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitThatArePhrase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ThatArePhraseContext thatArePhrase() throws RecognitionException {
		ThatArePhraseContext _localctx = new ThatArePhraseContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_thatArePhrase);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(124);
			match(THAT);
			setState(125);
			match(ARE);
			setState(126);
			descriptorSequence();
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
	public static class OnPhraseContext extends ParserRuleContext {
		public TerminalNode ON() { return getToken(EnglishQueryParser.ON, 0); }
		public ConceptContext concept() {
			return getRuleContext(ConceptContext.class,0);
		}
		public OnPhraseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_onPhrase; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterOnPhrase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitOnPhrase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitOnPhrase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OnPhraseContext onPhrase() throws RecognitionException {
		OnPhraseContext _localctx = new OnPhraseContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_onPhrase);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(128);
			match(ON);
			setState(129);
			concept();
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
	public static class InPhraseContext extends ParserRuleContext {
		public TerminalNode IN() { return getToken(EnglishQueryParser.IN, 0); }
		public QualifierContext qualifier() {
			return getRuleContext(QualifierContext.class,0);
		}
		public InPhraseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inPhrase; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterInPhrase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitInPhrase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitInPhrase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InPhraseContext inPhrase() throws RecognitionException {
		InPhraseContext _localctx = new InPhraseContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_inPhrase);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(131);
			match(IN);
			setState(132);
			qualifier();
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
	public static class MajoringPhraseContext extends ParserRuleContext {
		public TerminalNode MAJORING() { return getToken(EnglishQueryParser.MAJORING, 0); }
		public TerminalNode IN() { return getToken(EnglishQueryParser.IN, 0); }
		public QualifierContext qualifier() {
			return getRuleContext(QualifierContext.class,0);
		}
		public MajoringPhraseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_majoringPhrase; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterMajoringPhrase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitMajoringPhrase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitMajoringPhrase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MajoringPhraseContext majoringPhrase() throws RecognitionException {
		MajoringPhraseContext _localctx = new MajoringPhraseContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_majoringPhrase);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(134);
			match(MAJORING);
			setState(135);
			match(IN);
			setState(136);
			qualifier();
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
	public static class WithPhraseContext extends ParserRuleContext {
		public TerminalNode WITH() { return getToken(EnglishQueryParser.WITH, 0); }
		public ComparisonPhraseContext comparisonPhrase() {
			return getRuleContext(ComparisonPhraseContext.class,0);
		}
		public WithPhraseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_withPhrase; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterWithPhrase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitWithPhrase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitWithPhrase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WithPhraseContext withPhrase() throws RecognitionException {
		WithPhraseContext _localctx = new WithPhraseContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_withPhrase);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(138);
			match(WITH);
			setState(139);
			comparisonPhrase();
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
	public static class WhosePhraseContext extends ParserRuleContext {
		public TerminalNode WHOSE() { return getToken(EnglishQueryParser.WHOSE, 0); }
		public TerminalNode IDENTIFIER() { return getToken(EnglishQueryParser.IDENTIFIER, 0); }
		public BeVerbContext beVerb() {
			return getRuleContext(BeVerbContext.class,0);
		}
		public ComparatorContext comparator() {
			return getRuleContext(ComparatorContext.class,0);
		}
		public NumberContext number() {
			return getRuleContext(NumberContext.class,0);
		}
		public WhosePhraseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whosePhrase; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterWhosePhrase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitWhosePhrase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitWhosePhrase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhosePhraseContext whosePhrase() throws RecognitionException {
		WhosePhraseContext _localctx = new WhosePhraseContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_whosePhrase);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(141);
			match(WHOSE);
			setState(142);
			match(IDENTIFIER);
			setState(143);
			beVerb();
			setState(144);
			comparator();
			setState(145);
			number();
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
	public static class DescriptorSequenceContext extends ParserRuleContext {
		public List<DescriptorContext> descriptor() {
			return getRuleContexts(DescriptorContext.class);
		}
		public DescriptorContext descriptor(int i) {
			return getRuleContext(DescriptorContext.class,i);
		}
		public List<TerminalNode> AND() { return getTokens(EnglishQueryParser.AND); }
		public TerminalNode AND(int i) {
			return getToken(EnglishQueryParser.AND, i);
		}
		public DescriptorSequenceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_descriptorSequence; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterDescriptorSequence(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitDescriptorSequence(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitDescriptorSequence(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DescriptorSequenceContext descriptorSequence() throws RecognitionException {
		DescriptorSequenceContext _localctx = new DescriptorSequenceContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_descriptorSequence);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(147);
			descriptor();
			setState(152);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==AND) {
				{
				{
				setState(148);
				match(AND);
				setState(149);
				descriptor();
				}
				}
				setState(154);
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
	public static class DescriptorContext extends ParserRuleContext {
		public ConceptContext concept() {
			return getRuleContext(ConceptContext.class,0);
		}
		public QualifierContext qualifier() {
			return getRuleContext(QualifierContext.class,0);
		}
		public NegatedConceptContext negatedConcept() {
			return getRuleContext(NegatedConceptContext.class,0);
		}
		public DescriptorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_descriptor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterDescriptor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitDescriptor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitDescriptor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DescriptorContext descriptor() throws RecognitionException {
		DescriptorContext _localctx = new DescriptorContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_descriptor);
		try {
			setState(158);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case YOUNG:
			case HONOR:
			case FAILING:
			case HIGH:
				enterOuterAlt(_localctx, 1);
				{
				setState(155);
				concept();
				}
				break;
			case CS:
			case COMPUTER:
				enterOuterAlt(_localctx, 2);
				{
				setState(156);
				qualifier();
				}
				break;
			case NOT:
				enterOuterAlt(_localctx, 3);
				{
				setState(157);
				negatedConcept();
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
	public static class NegatedConceptContext extends ParserRuleContext {
		public TerminalNode NOT() { return getToken(EnglishQueryParser.NOT, 0); }
		public ConceptContext concept() {
			return getRuleContext(ConceptContext.class,0);
		}
		public NegatedConceptContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_negatedConcept; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterNegatedConcept(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitNegatedConcept(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitNegatedConcept(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NegatedConceptContext negatedConcept() throws RecognitionException {
		NegatedConceptContext _localctx = new NegatedConceptContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_negatedConcept);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(160);
			match(NOT);
			setState(161);
			concept();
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
	public static class ConceptContext extends ParserRuleContext {
		public TerminalNode YOUNG() { return getToken(EnglishQueryParser.YOUNG, 0); }
		public TerminalNode HONOR() { return getToken(EnglishQueryParser.HONOR, 0); }
		public TerminalNode ROLL() { return getToken(EnglishQueryParser.ROLL, 0); }
		public TerminalNode FAILING() { return getToken(EnglishQueryParser.FAILING, 0); }
		public TerminalNode HIGH() { return getToken(EnglishQueryParser.HIGH, 0); }
		public TerminalNode CREDIT() { return getToken(EnglishQueryParser.CREDIT, 0); }
		public TerminalNode LOAD() { return getToken(EnglishQueryParser.LOAD, 0); }
		public ConceptContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_concept; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterConcept(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitConcept(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitConcept(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConceptContext concept() throws RecognitionException {
		ConceptContext _localctx = new ConceptContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_concept);
		try {
			setState(170);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case YOUNG:
				enterOuterAlt(_localctx, 1);
				{
				setState(163);
				match(YOUNG);
				}
				break;
			case HONOR:
				enterOuterAlt(_localctx, 2);
				{
				setState(164);
				match(HONOR);
				setState(165);
				match(ROLL);
				}
				break;
			case FAILING:
				enterOuterAlt(_localctx, 3);
				{
				setState(166);
				match(FAILING);
				}
				break;
			case HIGH:
				enterOuterAlt(_localctx, 4);
				{
				setState(167);
				match(HIGH);
				setState(168);
				match(CREDIT);
				setState(169);
				match(LOAD);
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
	public static class QualifierContext extends ParserRuleContext {
		public TerminalNode CS() { return getToken(EnglishQueryParser.CS, 0); }
		public TerminalNode COMPUTER() { return getToken(EnglishQueryParser.COMPUTER, 0); }
		public TerminalNode SCIENCE() { return getToken(EnglishQueryParser.SCIENCE, 0); }
		public QualifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_qualifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterQualifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitQualifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitQualifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final QualifierContext qualifier() throws RecognitionException {
		QualifierContext _localctx = new QualifierContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_qualifier);
		try {
			setState(175);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CS:
				enterOuterAlt(_localctx, 1);
				{
				setState(172);
				match(CS);
				}
				break;
			case COMPUTER:
				enterOuterAlt(_localctx, 2);
				{
				setState(173);
				match(COMPUTER);
				setState(174);
				match(SCIENCE);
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
	public static class ComparisonPhraseContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(EnglishQueryParser.IDENTIFIER, 0); }
		public ComparatorContext comparator() {
			return getRuleContext(ComparatorContext.class,0);
		}
		public NumberContext number() {
			return getRuleContext(NumberContext.class,0);
		}
		public ComparisonPhraseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comparisonPhrase; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterComparisonPhrase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitComparisonPhrase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitComparisonPhrase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComparisonPhraseContext comparisonPhrase() throws RecognitionException {
		ComparisonPhraseContext _localctx = new ComparisonPhraseContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_comparisonPhrase);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(177);
			match(IDENTIFIER);
			setState(178);
			comparator();
			setState(179);
			number();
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
	public static class ComparatorContext extends ParserRuleContext {
		public TerminalNode ABOVE() { return getToken(EnglishQueryParser.ABOVE, 0); }
		public TerminalNode BELOW() { return getToken(EnglishQueryParser.BELOW, 0); }
		public TerminalNode GREATER() { return getToken(EnglishQueryParser.GREATER, 0); }
		public TerminalNode THAN() { return getToken(EnglishQueryParser.THAN, 0); }
		public TerminalNode LESS() { return getToken(EnglishQueryParser.LESS, 0); }
		public TerminalNode EQUAL() { return getToken(EnglishQueryParser.EQUAL, 0); }
		public TerminalNode TO() { return getToken(EnglishQueryParser.TO, 0); }
		public ComparatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comparator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterComparator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitComparator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitComparator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComparatorContext comparator() throws RecognitionException {
		ComparatorContext _localctx = new ComparatorContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_comparator);
		try {
			setState(189);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ABOVE:
				enterOuterAlt(_localctx, 1);
				{
				setState(181);
				match(ABOVE);
				}
				break;
			case BELOW:
				enterOuterAlt(_localctx, 2);
				{
				setState(182);
				match(BELOW);
				}
				break;
			case GREATER:
				enterOuterAlt(_localctx, 3);
				{
				setState(183);
				match(GREATER);
				setState(184);
				match(THAN);
				}
				break;
			case LESS:
				enterOuterAlt(_localctx, 4);
				{
				setState(185);
				match(LESS);
				setState(186);
				match(THAN);
				}
				break;
			case EQUAL:
				enterOuterAlt(_localctx, 5);
				{
				setState(187);
				match(EQUAL);
				setState(188);
				match(TO);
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
	public static class NumberContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(EnglishQueryParser.INT, 0); }
		public TerminalNode FLOAT() { return getToken(EnglishQueryParser.FLOAT, 0); }
		public NumberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_number; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitNumber(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NumberContext number() throws RecognitionException {
		NumberContext _localctx = new NumberContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_number);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(191);
			_la = _input.LA(1);
			if ( !(_la==FLOAT || _la==INT) ) {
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
	public static class BeVerbContext extends ParserRuleContext {
		public TerminalNode IS() { return getToken(EnglishQueryParser.IS, 0); }
		public TerminalNode ARE() { return getToken(EnglishQueryParser.ARE, 0); }
		public BeVerbContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_beVerb; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterBeVerb(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitBeVerb(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitBeVerb(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BeVerbContext beVerb() throws RecognitionException {
		BeVerbContext _localctx = new BeVerbContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_beVerb);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(193);
			_la = _input.LA(1);
			if ( !(_la==ARE || _la==IS) ) {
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
	public static class EntityContext extends ParserRuleContext {
		public TerminalNode STUDENTS() { return getToken(EnglishQueryParser.STUDENTS, 0); }
		public TerminalNode COURSES() { return getToken(EnglishQueryParser.COURSES, 0); }
		public EntityContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_entity; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterEntity(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitEntity(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitEntity(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EntityContext entity() throws RecognitionException {
		EntityContext _localctx = new EntityContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_entity);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(195);
			_la = _input.LA(1);
			if ( !(_la==STUDENTS || _la==COURSES) ) {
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
	public static class DeterminerContext extends ParserRuleContext {
		public TerminalNode THE() { return getToken(EnglishQueryParser.THE, 0); }
		public TerminalNode ALL() { return getToken(EnglishQueryParser.ALL, 0); }
		public DeterminerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_determiner; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).enterDeterminer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof EnglishQueryListener ) ((EnglishQueryListener)listener).exitDeterminer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof EnglishQueryVisitor ) return ((EnglishQueryVisitor<? extends T>)visitor).visitDeterminer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeterminerContext determiner() throws RecognitionException {
		DeterminerContext _localctx = new DeterminerContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_determiner);
		try {
			setState(201);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(197);
				match(THE);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(198);
				match(ALL);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(199);
				match(ALL);
				setState(200);
				match(THE);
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

	public static final String _serializedATN =
		"\u0004\u0001,\u00cc\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0001\u0000\u0001\u0000\u0003\u00005\b\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0003\u0001<\b\u0001\u0001\u0001"+
		"\u0001\u0001\u0003\u0001@\b\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0003\u0001F\b\u0001\u0001\u0001\u0001\u0001\u0003\u0001"+
		"J\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0005\u0003R\b\u0003\n\u0003\f\u0003U\t\u0003\u0001\u0004"+
		"\u0001\u0004\u0005\u0004Y\b\u0004\n\u0004\f\u0004\\\t\u0004\u0001\u0004"+
		"\u0004\u0004_\b\u0004\u000b\u0004\f\u0004`\u0001\u0004\u0001\u0004\u0005"+
		"\u0004e\b\u0004\n\u0004\f\u0004h\t\u0004\u0003\u0004j\b\u0004\u0001\u0005"+
		"\u0001\u0005\u0003\u0005n\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006w\b\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0005\u000e\u0097\b\u000e\n\u000e\f\u000e\u009a\t\u000e\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0003\u000f\u009f\b\u000f\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0003\u0011\u00ab\b\u0011\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0003\u0012\u00b0\b\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0003\u0014\u00be\b\u0014\u0001\u0015\u0001"+
		"\u0015\u0001\u0016\u0001\u0016\u0001\u0017\u0001\u0017\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u00ca\b\u0018\u0001\u0018\u0000"+
		"\u0000\u0019\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016"+
		"\u0018\u001a\u001c\u001e \"$&(*,.0\u0000\u0003\u0001\u0000)*\u0001\u0000"+
		"\r\u000e\u0001\u0000&\'\u00d3\u00002\u0001\u0000\u0000\u0000\u0002I\u0001"+
		"\u0000\u0000\u0000\u0004K\u0001\u0000\u0000\u0000\u0006N\u0001\u0000\u0000"+
		"\u0000\bi\u0001\u0000\u0000\u0000\nm\u0001\u0000\u0000\u0000\fv\u0001"+
		"\u0000\u0000\u0000\u000ex\u0001\u0000\u0000\u0000\u0010|\u0001\u0000\u0000"+
		"\u0000\u0012\u0080\u0001\u0000\u0000\u0000\u0014\u0083\u0001\u0000\u0000"+
		"\u0000\u0016\u0086\u0001\u0000\u0000\u0000\u0018\u008a\u0001\u0000\u0000"+
		"\u0000\u001a\u008d\u0001\u0000\u0000\u0000\u001c\u0093\u0001\u0000\u0000"+
		"\u0000\u001e\u009e\u0001\u0000\u0000\u0000 \u00a0\u0001\u0000\u0000\u0000"+
		"\"\u00aa\u0001\u0000\u0000\u0000$\u00af\u0001\u0000\u0000\u0000&\u00b1"+
		"\u0001\u0000\u0000\u0000(\u00bd\u0001\u0000\u0000\u0000*\u00bf\u0001\u0000"+
		"\u0000\u0000,\u00c1\u0001\u0000\u0000\u0000.\u00c3\u0001\u0000\u0000\u0000"+
		"0\u00c9\u0001\u0000\u0000\u000024\u0003\u0002\u0001\u000035\u0003\u0004"+
		"\u0002\u000043\u0001\u0000\u0000\u000045\u0001\u0000\u0000\u000056\u0001"+
		"\u0000\u0000\u000067\u0003\b\u0004\u000078\u0005\u0000\u0000\u00018\u0001"+
		"\u0001\u0000\u0000\u00009;\u0005\u0001\u0000\u0000:<\u00030\u0018\u0000"+
		";:\u0001\u0000\u0000\u0000;<\u0001\u0000\u0000\u0000<J\u0001\u0000\u0000"+
		"\u0000=?\u0005\u0002\u0000\u0000>@\u00030\u0018\u0000?>\u0001\u0000\u0000"+
		"\u0000?@\u0001\u0000\u0000\u0000@J\u0001\u0000\u0000\u0000AB\u0005\u0003"+
		"\u0000\u0000BC\u0005+\u0000\u0000CE\u0005\u0004\u0000\u0000DF\u00030\u0018"+
		"\u0000ED\u0001\u0000\u0000\u0000EF\u0001\u0000\u0000\u0000FJ\u0001\u0000"+
		"\u0000\u0000GJ\u0005\u0005\u0000\u0000HJ\u0005\u0006\u0000\u0000I9\u0001"+
		"\u0000\u0000\u0000I=\u0001\u0000\u0000\u0000IA\u0001\u0000\u0000\u0000"+
		"IG\u0001\u0000\u0000\u0000IH\u0001\u0000\u0000\u0000J\u0003\u0001\u0000"+
		"\u0000\u0000KL\u0003\u0006\u0003\u0000LM\u0005\t\u0000\u0000M\u0005\u0001"+
		"\u0000\u0000\u0000NS\u0005+\u0000\u0000OP\u0005(\u0000\u0000PR\u0005+"+
		"\u0000\u0000QO\u0001\u0000\u0000\u0000RU\u0001\u0000\u0000\u0000SQ\u0001"+
		"\u0000\u0000\u0000ST\u0001\u0000\u0000\u0000T\u0007\u0001\u0000\u0000"+
		"\u0000US\u0001\u0000\u0000\u0000VZ\u0003.\u0017\u0000WY\u0003\f\u0006"+
		"\u0000XW\u0001\u0000\u0000\u0000Y\\\u0001\u0000\u0000\u0000ZX\u0001\u0000"+
		"\u0000\u0000Z[\u0001\u0000\u0000\u0000[j\u0001\u0000\u0000\u0000\\Z\u0001"+
		"\u0000\u0000\u0000]_\u0003\n\u0005\u0000^]\u0001\u0000\u0000\u0000_`\u0001"+
		"\u0000\u0000\u0000`^\u0001\u0000\u0000\u0000`a\u0001\u0000\u0000\u0000"+
		"ab\u0001\u0000\u0000\u0000bf\u0003.\u0017\u0000ce\u0003\f\u0006\u0000"+
		"dc\u0001\u0000\u0000\u0000eh\u0001\u0000\u0000\u0000fd\u0001\u0000\u0000"+
		"\u0000fg\u0001\u0000\u0000\u0000gj\u0001\u0000\u0000\u0000hf\u0001\u0000"+
		"\u0000\u0000iV\u0001\u0000\u0000\u0000i^\u0001\u0000\u0000\u0000j\t\u0001"+
		"\u0000\u0000\u0000kn\u0003\"\u0011\u0000ln\u0003$\u0012\u0000mk\u0001"+
		"\u0000\u0000\u0000ml\u0001\u0000\u0000\u0000n\u000b\u0001\u0000\u0000"+
		"\u0000ow\u0003\u000e\u0007\u0000pw\u0003\u0010\b\u0000qw\u0003\u0012\t"+
		"\u0000rw\u0003\u0014\n\u0000sw\u0003\u0016\u000b\u0000tw\u0003\u0018\f"+
		"\u0000uw\u0003\u001a\r\u0000vo\u0001\u0000\u0000\u0000vp\u0001\u0000\u0000"+
		"\u0000vq\u0001\u0000\u0000\u0000vr\u0001\u0000\u0000\u0000vs\u0001\u0000"+
		"\u0000\u0000vt\u0001\u0000\u0000\u0000vu\u0001\u0000\u0000\u0000w\r\u0001"+
		"\u0000\u0000\u0000xy\u0005\n\u0000\u0000yz\u0005\r\u0000\u0000z{\u0003"+
		"\u001c\u000e\u0000{\u000f\u0001\u0000\u0000\u0000|}\u0005\u000b\u0000"+
		"\u0000}~\u0005\r\u0000\u0000~\u007f\u0003\u001c\u000e\u0000\u007f\u0011"+
		"\u0001\u0000\u0000\u0000\u0080\u0081\u0005\u0011\u0000\u0000\u0081\u0082"+
		"\u0003\"\u0011\u0000\u0082\u0013\u0001\u0000\u0000\u0000\u0083\u0084\u0005"+
		"\u0010\u0000\u0000\u0084\u0085\u0003$\u0012\u0000\u0085\u0015\u0001\u0000"+
		"\u0000\u0000\u0086\u0087\u0005\u0012\u0000\u0000\u0087\u0088\u0005\u0010"+
		"\u0000\u0000\u0088\u0089\u0003$\u0012\u0000\u0089\u0017\u0001\u0000\u0000"+
		"\u0000\u008a\u008b\u0005\u000f\u0000\u0000\u008b\u008c\u0003&\u0013\u0000"+
		"\u008c\u0019\u0001\u0000\u0000\u0000\u008d\u008e\u0005\f\u0000\u0000\u008e"+
		"\u008f\u0005+\u0000\u0000\u008f\u0090\u0003,\u0016\u0000\u0090\u0091\u0003"+
		"(\u0014\u0000\u0091\u0092\u0003*\u0015\u0000\u0092\u001b\u0001\u0000\u0000"+
		"\u0000\u0093\u0098\u0003\u001e\u000f\u0000\u0094\u0095\u0005\u0013\u0000"+
		"\u0000\u0095\u0097\u0003\u001e\u000f\u0000\u0096\u0094\u0001\u0000\u0000"+
		"\u0000\u0097\u009a\u0001\u0000\u0000\u0000\u0098\u0096\u0001\u0000\u0000"+
		"\u0000\u0098\u0099\u0001\u0000\u0000\u0000\u0099\u001d\u0001\u0000\u0000"+
		"\u0000\u009a\u0098\u0001\u0000\u0000\u0000\u009b\u009f\u0003\"\u0011\u0000"+
		"\u009c\u009f\u0003$\u0012\u0000\u009d\u009f\u0003 \u0010\u0000\u009e\u009b"+
		"\u0001\u0000\u0000\u0000\u009e\u009c\u0001\u0000\u0000\u0000\u009e\u009d"+
		"\u0001\u0000\u0000\u0000\u009f\u001f\u0001\u0000\u0000\u0000\u00a0\u00a1"+
		"\u0005\u0014\u0000\u0000\u00a1\u00a2\u0003\"\u0011\u0000\u00a2!\u0001"+
		"\u0000\u0000\u0000\u00a3\u00ab\u0005\u0015\u0000\u0000\u00a4\u00a5\u0005"+
		"\u0016\u0000\u0000\u00a5\u00ab\u0005\u0017\u0000\u0000\u00a6\u00ab\u0005"+
		"\u0018\u0000\u0000\u00a7\u00a8\u0005\u0019\u0000\u0000\u00a8\u00a9\u0005"+
		"\u001a\u0000\u0000\u00a9\u00ab\u0005\u001b\u0000\u0000\u00aa\u00a3\u0001"+
		"\u0000\u0000\u0000\u00aa\u00a4\u0001\u0000\u0000\u0000\u00aa\u00a6\u0001"+
		"\u0000\u0000\u0000\u00aa\u00a7\u0001\u0000\u0000\u0000\u00ab#\u0001\u0000"+
		"\u0000\u0000\u00ac\u00b0\u0005\u001c\u0000\u0000\u00ad\u00ae\u0005\u001d"+
		"\u0000\u0000\u00ae\u00b0\u0005\u001e\u0000\u0000\u00af\u00ac\u0001\u0000"+
		"\u0000\u0000\u00af\u00ad\u0001\u0000\u0000\u0000\u00b0%\u0001\u0000\u0000"+
		"\u0000\u00b1\u00b2\u0005+\u0000\u0000\u00b2\u00b3\u0003(\u0014\u0000\u00b3"+
		"\u00b4\u0003*\u0015\u0000\u00b4\'\u0001\u0000\u0000\u0000\u00b5\u00be"+
		"\u0005\u001f\u0000\u0000\u00b6\u00be\u0005 \u0000\u0000\u00b7\u00b8\u0005"+
		"!\u0000\u0000\u00b8\u00be\u0005$\u0000\u0000\u00b9\u00ba\u0005\"\u0000"+
		"\u0000\u00ba\u00be\u0005$\u0000\u0000\u00bb\u00bc\u0005#\u0000\u0000\u00bc"+
		"\u00be\u0005%\u0000\u0000\u00bd\u00b5\u0001\u0000\u0000\u0000\u00bd\u00b6"+
		"\u0001\u0000\u0000\u0000\u00bd\u00b7\u0001\u0000\u0000\u0000\u00bd\u00b9"+
		"\u0001\u0000\u0000\u0000\u00bd\u00bb\u0001\u0000\u0000\u0000\u00be)\u0001"+
		"\u0000\u0000\u0000\u00bf\u00c0\u0007\u0000\u0000\u0000\u00c0+\u0001\u0000"+
		"\u0000\u0000\u00c1\u00c2\u0007\u0001\u0000\u0000\u00c2-\u0001\u0000\u0000"+
		"\u0000\u00c3\u00c4\u0007\u0002\u0000\u0000\u00c4/\u0001\u0000\u0000\u0000"+
		"\u00c5\u00ca\u0005\u0007\u0000\u0000\u00c6\u00ca\u0005\b\u0000\u0000\u00c7"+
		"\u00c8\u0005\b\u0000\u0000\u00c8\u00ca\u0005\u0007\u0000\u0000\u00c9\u00c5"+
		"\u0001\u0000\u0000\u0000\u00c9\u00c6\u0001\u0000\u0000\u0000\u00c9\u00c7"+
		"\u0001\u0000\u0000\u0000\u00ca1\u0001\u0000\u0000\u0000\u00124;?EISZ`"+
		"fimv\u0098\u009e\u00aa\u00af\u00bd\u00c9";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}