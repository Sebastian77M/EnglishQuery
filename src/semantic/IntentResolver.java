package semantic;

import ast.IntentQueryNode;
import ast.IntentType;
import ast.ModifierNode;
import ast.ResolvedQueryNode;
import ast.SortDirection;

import java.util.ArrayList;
import java.util.List;

public class IntentResolver {
    private final Schema schema;

    public IntentResolver(Schema schema) {
        this.schema = schema;
    }

    public ResolvedQueryNode resolve(IntentQueryNode query) throws SemanticException {
        String tableName = query.getEntity();

        if (!schema.hasTable(tableName)) {
            throw new SemanticException("Semantic error: table '" + tableName + "' does not exist.");
        }

        TableInfo table = schema.getTable(tableName);
        List<String> conditions = new ArrayList<>();
        String orderByColumn = null;
        SortDirection direction = null;
        String aggregateField = query.getAggregateField();

        for (String projectionField : query.getProjectionFields()) {
            if (!table.hasColumn(projectionField)) {
                throw new SemanticException(
                        "Semantic error: projection field '" + projectionField
                                + "' does not exist in table '" + tableName + "'."
                );
            }
        }

        for (ModifierNode modifier : query.getModifiers()) {
            switch (modifier.getKind()) {
                case "concept":
                    conditions.add(resolveConcept(table, modifier.getValue()));
                    break;
                case "negatedConcept":
                    conditions.add("NOT (" + resolveConcept(table, modifier.getValue()) + ")");
                    break;
                case "qualifier":
                    conditions.add(resolveQualifier(table, modifier.getValue()));
                    break;
                case "comparison":
                    conditions.add(resolveComparison(table, modifier));
                    break;
                default:
                    throw new SemanticException("Semantic error: unsupported modifier type '" + modifier.getKind() + "'.");
            }
        }

        if (query.getIntentType() == IntentType.TOP) {
            orderByColumn = inferRankingField(table);
            direction = SortDirection.DESC;
        } else if (query.getIntentType() == IntentType.LOWEST) {
            orderByColumn = inferRankingField(table);
            direction = SortDirection.ASC;
        }

        if (query.getIntentType() == IntentType.AVERAGE) {
            if (aggregateField == null || !table.hasColumn(aggregateField)) {
                throw new SemanticException(
                        "Semantic error: aggregate field '" + aggregateField
                                + "' does not exist in table '" + tableName + "'."
                );
            }

            DataType type = table.getColumnType(aggregateField);
            if (type != DataType.INT && type != DataType.FLOAT) {
                throw new SemanticException(
                        "Semantic error: AVERAGE requires a numeric field, but '"
                                + aggregateField + "' is " + type + "."
                );
            }
        }

        return new ResolvedQueryNode(
                tableName,
                query.getIntentType(),
                aggregateField,
                query.getProjectionFields(),
                conditions,
                orderByColumn,
                direction
        );
    }

    private String resolveConcept(TableInfo table, String concept) throws SemanticException {
        switch (concept) {
            case "young":
                requireColumn(table, "age", concept);
                return "age < 18";
            case "honor roll":
                requireColumn(table, "gpa", concept);
                return "gpa >= 3.5";
            case "failing":
                requireColumn(table, "gpa", concept);
                return "gpa < 2.0";
            case "high credit load":
                requireColumn(table, "credits", concept);
                return "credits >= 4";
            default:
                throw new SemanticException("Semantic error: unknown concept '" + concept + "'.");
        }
    }

    private String resolveQualifier(TableInfo table, String qualifier) throws SemanticException {
        switch (qualifier) {
            case "cs":
            case "computer science":
                requireColumn(table, "major", qualifier);
                return "major = 'CS'";
            default:
                throw new SemanticException("Semantic error: unknown qualifier '" + qualifier + "'.");
        }
    }

    private String resolveComparison(TableInfo table, ModifierNode modifier) throws SemanticException {
        String field = modifier.getField();
        String comparator = modifier.getComparator();
        String number = modifier.getNumber();

        if (!table.hasColumn(field)) {
            throw new SemanticException(
                    "Semantic error: field '" + field + "' does not exist in table '" + table.getName() + "'."
            );
        }

        DataType type = table.getColumnType(field);
        if (type != DataType.INT && type != DataType.FLOAT) {
            throw new SemanticException(
                    "Semantic error: numeric comparison is not valid for field '" + field + "'."
            );
        }

        return field + " " + mapComparator(comparator) + " " + number;
    }

    private String mapComparator(String comparator) throws SemanticException {
        switch (comparator) {
            case "above":
            case "greater than":
                return ">";
            case "below":
            case "less than":
                return "<";
            case "equal to":
                return "=";
            default:
                throw new SemanticException("Semantic error: unknown comparator '" + comparator + "'.");
        }
    }

    private String inferRankingField(TableInfo table) throws SemanticException {
        if (table.hasColumn("gpa")) {
            return "gpa";
        }
        if (table.hasColumn("credits")) {
            return "credits";
        }
        throw new SemanticException(
                "Semantic error: cannot infer ranking field for table '" + table.getName() + "'."
        );
    }

    private void requireColumn(TableInfo table, String columnName, String concept) throws SemanticException {
        if (!table.hasColumn(columnName)) {
            throw new SemanticException(
                    "Semantic error: concept '" + concept + "' is not valid for table '" + table.getName() + "'."
            );
        }
    }
}