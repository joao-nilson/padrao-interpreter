package padroescomportamentais.searchfilter;

public class GreaterThanExpression implements Expression {

    private String field;
    private int value;

    public GreaterThanExpression(String field, int value) {
        this.field = field;
        this.value = value;
    }

    @Override
    public boolean interpret(Book book) {
        return Integer.parseInt(book.get(field)) > value;
    }
}
