// Generated from grammar/EnglishQuery.g4 by ANTLR 4.13.1

package generated;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link EnglishQueryParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface EnglishQueryVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#query}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQuery(EnglishQueryParser.QueryContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#intent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntent(EnglishQueryParser.IntentContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#projection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProjection(EnglishQueryParser.ProjectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#fieldList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFieldList(EnglishQueryParser.FieldListContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#request}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRequest(EnglishQueryParser.RequestContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#prefixDescriptor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrefixDescriptor(EnglishQueryParser.PrefixDescriptorContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#postEntityPhrase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostEntityPhrase(EnglishQueryParser.PostEntityPhraseContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#whoArePhrase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhoArePhrase(EnglishQueryParser.WhoArePhraseContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#thatArePhrase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThatArePhrase(EnglishQueryParser.ThatArePhraseContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#onPhrase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOnPhrase(EnglishQueryParser.OnPhraseContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#inPhrase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInPhrase(EnglishQueryParser.InPhraseContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#majoringPhrase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMajoringPhrase(EnglishQueryParser.MajoringPhraseContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#withPhrase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWithPhrase(EnglishQueryParser.WithPhraseContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#whosePhrase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhosePhrase(EnglishQueryParser.WhosePhraseContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#descriptorSequence}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDescriptorSequence(EnglishQueryParser.DescriptorSequenceContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#descriptor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDescriptor(EnglishQueryParser.DescriptorContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#negatedConcept}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNegatedConcept(EnglishQueryParser.NegatedConceptContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#concept}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConcept(EnglishQueryParser.ConceptContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#qualifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQualifier(EnglishQueryParser.QualifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#comparisonPhrase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparisonPhrase(EnglishQueryParser.ComparisonPhraseContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#comparator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparator(EnglishQueryParser.ComparatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#number}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumber(EnglishQueryParser.NumberContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#beVerb}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeVerb(EnglishQueryParser.BeVerbContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#entity}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEntity(EnglishQueryParser.EntityContext ctx);
	/**
	 * Visit a parse tree produced by {@link EnglishQueryParser#determiner}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeterminer(EnglishQueryParser.DeterminerContext ctx);
}