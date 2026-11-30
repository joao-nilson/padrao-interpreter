package padroescomportamentais.searchfilter;

public class EqualsExpression implements Expression {

    private String field;
    private String value;

    public EqualsExpression(String field, String value) {
        this.field = field;
        this.value = value;
    }

    @Override
    public boolean interpret(Book book) {
        return book.get(field).equalsIgnoreCase(value);
    }
}
