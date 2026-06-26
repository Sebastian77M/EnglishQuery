package semantic;

import java.util.HashMap;
import java.util.Map;

public class Schema {
    private final Map<String, TableInfo> tables = new HashMap<>();

    public Schema() {
        loadBuiltInSchema();
    }

    private void loadBuiltInSchema() {
        TableInfo students = new TableInfo("students");
        students.addColumn("id", DataType.INT);
        students.addColumn("name", DataType.STRING);
        students.addColumn("age", DataType.INT);
        students.addColumn("major", DataType.STRING);
        students.addColumn("gpa", DataType.FLOAT);
        tables.put("students", students);

        TableInfo courses = new TableInfo("courses");
        courses.addColumn("id", DataType.INT);
        courses.addColumn("title", DataType.STRING);
        courses.addColumn("credits", DataType.INT);
        tables.put("courses", courses);
    }

    public boolean hasTable(String tableName) {
        return tables.containsKey(tableName);
    }

    public TableInfo getTable(String tableName) {
        return tables.get(tableName);
    }
}