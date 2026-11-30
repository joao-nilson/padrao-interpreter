package padroescomportamentais.searchfilter;

public class LessThanExpression implements Expression {

    private String field;
    private int value;

    public LessThanExpression(String field, int value) {
        this.field = field;
        this.value = value;
    }

    @Override
    public boolean interpret(Book book) {
        return Integer.parseInt(book.get(field)) < value;
    }
}
