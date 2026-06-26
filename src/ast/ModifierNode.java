package ast;

public class ModifierNode {
    private final String kind;
    private final String value;
    private final String field;
    private final String comparator;
    private final String number;

    public ModifierNode(String kind, String value, String field, String comparator, String number) {
        this.kind = kind;
        this.value = value;
        this.field = field;
        this.comparator = comparator;
        this.number = number;
    }

    public String getKind() {
        return kind;
    }

    public String getValue() {
        return value;
    }

    public String getField() {
        return field;
    }

    public String getComparator() {
        return comparator;
    }

    public String getNumber() {
        return number;
    }
}