// Generated from grammar/EnglishQuery.g4 by ANTLR 4.13.1

package generated;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link EnglishQueryParser}.
 */
public interface EnglishQueryListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#query}.
	 * @param ctx the parse tree
	 */
	void enterQuery(EnglishQueryParser.QueryContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#query}.
	 * @param ctx the parse tree
	 */
	void exitQuery(EnglishQueryParser.QueryContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#intent}.
	 * @param ctx the parse tree
	 */
	void enterIntent(EnglishQueryParser.IntentContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#intent}.
	 * @param ctx the parse tree
	 */
	void exitIntent(EnglishQueryParser.IntentContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#projection}.
	 * @param ctx the parse tree
	 */
	void enterProjection(EnglishQueryParser.ProjectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#projection}.
	 * @param ctx the parse tree
	 */
	void exitProjection(EnglishQueryParser.ProjectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#fieldList}.
	 * @param ctx the parse tree
	 */
	void enterFieldList(EnglishQueryParser.FieldListContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#fieldList}.
	 * @param ctx the parse tree
	 */
	void exitFieldList(EnglishQueryParser.FieldListContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#request}.
	 * @param ctx the parse tree
	 */
	void enterRequest(EnglishQueryParser.RequestContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#request}.
	 * @param ctx the parse tree
	 */
	void exitRequest(EnglishQueryParser.RequestContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#prefixDescriptor}.
	 * @param ctx the parse tree
	 */
	void enterPrefixDescriptor(EnglishQueryParser.PrefixDescriptorContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#prefixDescriptor}.
	 * @param ctx the parse tree
	 */
	void exitPrefixDescriptor(EnglishQueryParser.PrefixDescriptorContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#postEntityPhrase}.
	 * @param ctx the parse tree
	 */
	void enterPostEntityPhrase(EnglishQueryParser.PostEntityPhraseContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#postEntityPhrase}.
	 * @param ctx the parse tree
	 */
	void exitPostEntityPhrase(EnglishQueryParser.PostEntityPhraseContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#whoArePhrase}.
	 * @param ctx the parse tree
	 */
	void enterWhoArePhrase(EnglishQueryParser.WhoArePhraseContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#whoArePhrase}.
	 * @param ctx the parse tree
	 */
	void exitWhoArePhrase(EnglishQueryParser.WhoArePhraseContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#thatArePhrase}.
	 * @param ctx the parse tree
	 */
	void enterThatArePhrase(EnglishQueryParser.ThatArePhraseContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#thatArePhrase}.
	 * @param ctx the parse tree
	 */
	void exitThatArePhrase(EnglishQueryParser.ThatArePhraseContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#onPhrase}.
	 * @param ctx the parse tree
	 */
	void enterOnPhrase(EnglishQueryParser.OnPhraseContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#onPhrase}.
	 * @param ctx the parse tree
	 */
	void exitOnPhrase(EnglishQueryParser.OnPhraseContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#inPhrase}.
	 * @param ctx the parse tree
	 */
	void enterInPhrase(EnglishQueryParser.InPhraseContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#inPhrase}.
	 * @param ctx the parse tree
	 */
	void exitInPhrase(EnglishQueryParser.InPhraseContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#majoringPhrase}.
	 * @param ctx the parse tree
	 */
	void enterMajoringPhrase(EnglishQueryParser.MajoringPhraseContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#majoringPhrase}.
	 * @param ctx the parse tree
	 */
	void exitMajoringPhrase(EnglishQueryParser.MajoringPhraseContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#withPhrase}.
	 * @param ctx the parse tree
	 */
	void enterWithPhrase(EnglishQueryParser.WithPhraseContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#withPhrase}.
	 * @param ctx the parse tree
	 */
	void exitWithPhrase(EnglishQueryParser.WithPhraseContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#whosePhrase}.
	 * @param ctx the parse tree
	 */
	void enterWhosePhrase(EnglishQueryParser.WhosePhraseContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#whosePhrase}.
	 * @param ctx the parse tree
	 */
	void exitWhosePhrase(EnglishQueryParser.WhosePhraseContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#descriptorSequence}.
	 * @param ctx the parse tree
	 */
	void enterDescriptorSequence(EnglishQueryParser.DescriptorSequenceContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#descriptorSequence}.
	 * @param ctx the parse tree
	 */
	void exitDescriptorSequence(EnglishQueryParser.DescriptorSequenceContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#descriptor}.
	 * @param ctx the parse tree
	 */
	void enterDescriptor(EnglishQueryParser.DescriptorContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#descriptor}.
	 * @param ctx the parse tree
	 */
	void exitDescriptor(EnglishQueryParser.DescriptorContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#negatedConcept}.
	 * @param ctx the parse tree
	 */
	void enterNegatedConcept(EnglishQueryParser.NegatedConceptContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#negatedConcept}.
	 * @param ctx the parse tree
	 */
	void exitNegatedConcept(EnglishQueryParser.NegatedConceptContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#concept}.
	 * @param ctx the parse tree
	 */
	void enterConcept(EnglishQueryParser.ConceptContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#concept}.
	 * @param ctx the parse tree
	 */
	void exitConcept(EnglishQueryParser.ConceptContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#qualifier}.
	 * @param ctx the parse tree
	 */
	void enterQualifier(EnglishQueryParser.QualifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#qualifier}.
	 * @param ctx the parse tree
	 */
	void exitQualifier(EnglishQueryParser.QualifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#comparisonPhrase}.
	 * @param ctx the parse tree
	 */
	void enterComparisonPhrase(EnglishQueryParser.ComparisonPhraseContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#comparisonPhrase}.
	 * @param ctx the parse tree
	 */
	void exitComparisonPhrase(EnglishQueryParser.ComparisonPhraseContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#comparator}.
	 * @param ctx the parse tree
	 */
	void enterComparator(EnglishQueryParser.ComparatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#comparator}.
	 * @param ctx the parse tree
	 */
	void exitComparator(EnglishQueryParser.ComparatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#number}.
	 * @param ctx the parse tree
	 */
	void enterNumber(EnglishQueryParser.NumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#number}.
	 * @param ctx the parse tree
	 */
	void exitNumber(EnglishQueryParser.NumberContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#beVerb}.
	 * @param ctx the parse tree
	 */
	void enterBeVerb(EnglishQueryParser.BeVerbContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#beVerb}.
	 * @param ctx the parse tree
	 */
	void exitBeVerb(EnglishQueryParser.BeVerbContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#entity}.
	 * @param ctx the parse tree
	 */
	void enterEntity(EnglishQueryParser.EntityContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#entity}.
	 * @param ctx the parse tree
	 */
	void exitEntity(EnglishQueryParser.EntityContext ctx);
	/**
	 * Enter a parse tree produced by {@link EnglishQueryParser#determiner}.
	 * @param ctx the parse tree
	 */
	void enterDeterminer(EnglishQueryParser.DeterminerContext ctx);
	/**
	 * Exit a parse tree produced by {@link EnglishQueryParser#determiner}.
	 * @param ctx the parse tree
	 */
	void exitDeterminer(EnglishQueryParser.DeterminerContext ctx);
}