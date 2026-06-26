package ast;

import java.util.ArrayList;
import java.util.List;

public class ResolvedQueryNode {
    private final String tableName;
    private final IntentType intentType;
    private final String aggregateField;
    private final List<String> projectionFields;
    private final List<String> conditions;
    private final String orderByColumn;
    private final SortDirection sortDirection;

    public ResolvedQueryNode(
            String tableName,
            IntentType intentType,
            String aggregateField,
            List<String> projectionFields,
            List<String> conditions,
            String orderByColumn,
            SortDirection sortDirection
    ) {
        this.tableName = tableName;
        this.intentType = intentType;
        this.aggregateField = aggregateField;
        this.projectionFields = projectionFields != null ? projectionFields : new ArrayList<>();
        this.conditions = conditions != null ? conditions : new ArrayList<>();
        this.orderByColumn = orderByColumn;
        this.sortDirection = sortDirection;
    }

    public String getTableName() {
        return tableName;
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

    public List<String> getConditions() {
        return conditions;
    }

    public String getOrderByColumn() {
        return orderByColumn;
    }

    public SortDirection getSortDirection() {
        return sortDirection;
    }
}