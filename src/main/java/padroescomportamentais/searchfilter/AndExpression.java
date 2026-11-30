package padroescomportamentais.searchfilter;

public class AndExpression implements Expression {

    private Expression left;
    private Expression right;

    public AndExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public boolean interpret(Book book) {
        return left.interpret(book) && right.interpret(book);
    }
}
