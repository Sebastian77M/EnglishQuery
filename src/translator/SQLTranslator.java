package translator;

import ast.IntentType;
import ast.ResolvedQueryNode;
import ast.SortDirection;

import java.util.StringJoiner;

public class SQLTranslator {

    public String translate(ResolvedQueryNode query) {
        StringBuilder sql = new StringBuilder();

        if (query.getIntentType() == IntentType.COUNT) {
            sql.append("SELECT COUNT(*)");
        } else if (query.getIntentType() == IntentType.AVERAGE) {
            sql.append("SELECT AVG(").append(query.getAggregateField()).append(")");
        } else if (!query.getProjectionFields().isEmpty()) {
            StringJoiner projectionJoiner = new StringJoiner(", ");
            for (String field : query.getProjectionFields()) {
                projectionJoiner.add(field);
            }
            sql.append("SELECT ").append(projectionJoiner);
        } else {
            sql.append("SELECT *");
        }

        sql.append(" FROM ").append(query.getTableName());

        if (!query.getConditions().isEmpty()) {
            StringJoiner conditionJoiner = new StringJoiner(" AND ");
            for (String condition : query.getConditions()) {
                conditionJoiner.add(condition);
            }
            sql.append(" WHERE ").append(conditionJoiner);
        }

        if (query.getOrderByColumn() != null) {
            sql.append(" ORDER BY ").append(query.getOrderByColumn());
            SortDirection direction = query.getSortDirection();
            if (direction != null) {
                sql.append(" ").append(direction);
            }
        }

        sql.append(";");
        return sql.toString();
    }
}