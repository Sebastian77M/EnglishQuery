package ast;

import java.util.ArrayList;
import java.util.List;

public class IntentQueryNode {
    private final IntentType intentType;
    private final String aggregateField;
    private final List<String> projectionFields;
    private final String entity;
    private final List<ModifierNode> modifiers;

    public IntentQueryNode(
            IntentType intentType,
            String aggregateField,
            List<String> projectionFields,
            String entity,
            List<ModifierNode> modifiers
    ) {
        this.intentType = intentType;
        this.aggregateField = aggregateField;
        this.projectionFields = projectionFields != null ? projectionFields : new ArrayList<>();
        this.entity = entity;
        this.modifiers = modifiers != null ? modifiers : new ArrayList<>();
    }

    public IntentType getIntentType() {
        return intentType;
    }

    public String getAggregateField() {
        return aggregateField;
    }

    public List<String> getProjectionFields() {
        return projectionFields;
    }

    public String getEntity() {
        return entity;
    }

    public List<ModifierNode> getModifiers() {
        return modifiers;
    }
}