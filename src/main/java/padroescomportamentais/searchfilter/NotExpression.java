package padroescomportamentais.searchfilter;

public class NotExpression implements Expression {

    private Expression expression;

    public NotExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public boolean interpret(Book book) {
        return !expression.interpret(book);
    }
}
