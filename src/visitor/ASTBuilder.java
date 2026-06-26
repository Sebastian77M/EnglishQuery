package visitor;

import ast.IntentQueryNode;
import ast.IntentType;
import ast.ModifierNode;
import generated.EnglishQueryBaseVisitor;
import generated.EnglishQueryParser;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.ArrayList;
import java.util.List;

public class ASTBuilder extends EnglishQueryBaseVisitor<Object> {

    @Override
    public IntentQueryNode visitQuery(EnglishQueryParser.QueryContext ctx) {
        IntentType intentType;
        String aggregateField = null;

        if (ctx.intent().LIST() != null) {
            intentType = IntentType.LIST;
        } else if (ctx.intent().COUNT() != null) {
            intentType = IntentType.COUNT;
        } else if (ctx.intent().AVERAGE() != null) {
            intentType = IntentType.AVERAGE;
            aggregateField = ctx.intent().field.getText();
        } else if (ctx.intent().TOP() != null) {
            intentType = IntentType.TOP;
        } else {
            intentType = IntentType.LOWEST;
        }

        List<String> projectionFields = new ArrayList<>();
        if (ctx.projection() != null) {
            for (TerminalNode id : ctx.projection().fieldList().IDENTIFIER()) {
                projectionFields.add(id.getText());
            }
        }

        String entity = ctx.request().entity().getText().toLowerCase();
        List<ModifierNode> modifiers = new ArrayList<>();

        for (EnglishQueryParser.PrefixDescriptorContext pctx : ctx.request().prefixDescriptor()) {
            modifiers.add((ModifierNode) visit(pctx));
        }

        for (EnglishQueryParser.PostEntityPhraseContext pctx : ctx.request().postEntityPhrase()) {
            modifiers.addAll(collectPostEntityModifiers(pctx));
        }

        return new IntentQueryNode(intentType, aggregateField, projectionFields, entity, modifiers);
    }

    private List<ModifierNode> collectPostEntityModifiers(EnglishQueryParser.PostEntityPhraseContext ctx) {
        List<ModifierNode> list = new ArrayList<>();

        if (ctx.onPhrase() != null) {
            list.add((ModifierNode) visit(ctx.onPhrase().concept()));
        } else if (ctx.inPhrase() != null) {
            list.add((ModifierNode) visit(ctx.inPhrase().qualifier()));
        } else if (ctx.majoringPhrase() != null) {
            list.add((ModifierNode) visit(ctx.majoringPhrase().qualifier()));
        } else if (ctx.withPhrase() != null) {
            list.add((ModifierNode) visit(ctx.withPhrase().comparisonPhrase()));
        } else if (ctx.whosePhrase() != null) {
            list.add(visitWhosePhrase(ctx.whosePhrase()));
        } else if (ctx.whoArePhrase() != null) {
            for (EnglishQueryParser.DescriptorContext dctx : ctx.whoArePhrase().descriptorSequence().descriptor()) {
                list.add((ModifierNode) visit(dctx));
            }
        } else if (ctx.thatArePhrase() != null) {
            for (EnglishQueryParser.DescriptorContext dctx : ctx.thatArePhrase().descriptorSequence().descriptor()) {
                list.add((ModifierNode) visit(dctx));
            }
        }

        return list;
    }

    @Override
    public ModifierNode visitPrefixDescriptor(EnglishQueryParser.PrefixDescriptorContext ctx) {
        if (ctx.concept() != null) {
            return (ModifierNode) visit(ctx.concept());
        }
        return (ModifierNode) visit(ctx.qualifier());
    }

    @Override
    public ModifierNode visitDescriptor(EnglishQueryParser.DescriptorContext ctx) {
        if (ctx.concept() != null) {
            return (ModifierNode) visit(ctx.concept());
        }
        if (ctx.qualifier() != null) {
            return (ModifierNode) visit(ctx.qualifier());
        }
        return (ModifierNode) visit(ctx.negatedConcept());
    }

    @Override
    public ModifierNode visitConcept(EnglishQueryParser.ConceptContext ctx) {
        return new ModifierNode("concept", normalize(ctx.getText()), null, null, null);
    }

    @Override
    public ModifierNode visitQualifier(EnglishQueryParser.QualifierContext ctx) {
        return new ModifierNode("qualifier", normalize(ctx.getText()), null, null, null);
    }

    @Override
    public ModifierNode visitNegatedConcept(EnglishQueryParser.NegatedConceptContext ctx) {
        return new ModifierNode("negatedConcept", normalize(ctx.concept().getText()), null, null, null);
    }

    @Override
    public ModifierNode visitComparisonPhrase(EnglishQueryParser.ComparisonPhraseContext ctx) {
        return new ModifierNode(
                "comparison",
                null,
                ctx.IDENTIFIER().getText(),
                normalize(ctx.comparator().getText()),
                ctx.number().getText()
        );
    }

    public ModifierNode visitWhosePhrase(EnglishQueryParser.WhosePhraseContext ctx) {
        return new ModifierNode(
                "comparison",
                null,
                ctx.IDENTIFIER().getText(),
                normalize(ctx.comparator().getText()),
                ctx.number().getText()
        );
    }

    private String normalize(String text) {
        return text.replaceAll("\\s+", " ").trim().toLowerCase();
    }
}