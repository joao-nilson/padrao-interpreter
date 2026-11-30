package padroescomportamentais.searchfilter;

public class OrExpression implements Expression {

    private Expression left;
    private Expression right;

    public OrExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public boolean interpret(Book book) {
        return left.interpret(book) || right.interpret(book);
    }
}
