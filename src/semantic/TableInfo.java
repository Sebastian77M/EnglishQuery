package semantic;

import java.util.HashMap;
import java.util.Map;

public class TableInfo {
    private final String name;
    private final Map<String, DataType> columns;

    public TableInfo(String name) {
        this.name = name;
        this.columns = new HashMap<>();
    }

    public void addColumn(String columnName, DataType type) {
        columns.put(columnName, type);
    }

    public boolean hasColumn(String columnName) {
        return columns.containsKey(columnName);
    }

    public DataType getColumnType(String columnName) {
        return columns.get(columnName);
    }

    public String getName() {
        return name;
    }

    public Map<String, DataType> getColumns() {
        return columns;
    }
}