package padroescomportamentais.searchfilter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExpressionTest {

    private Book book = new Book("The Hobbit", "Tolkien", 1937, "fantasy");

    @Test
    void deveInterpretarEquals() {
        assertTrue(new EqualsExpression("author", "tolkien").interpret(book));
        assertFalse(new EqualsExpression("author", "herbert").interpret(book));
    }

    @Test
    void deveInterpretarGreaterThan() {
        assertTrue(new GreaterThanExpression("year", 1900).interpret(book));
        assertFalse(new GreaterThanExpression("year", 1937).interpret(book));
    }

    @Test
    void deveInterpretarLessThan() {
        assertTrue(new LessThanExpression("year", 2000).interpret(book));
        assertFalse(new LessThanExpression("year", 1937).interpret(book));
    }

    @Test
    void deveInterpretarAnd() {
        Expression tolkien = new EqualsExpression("author", "tolkien");
        Expression poetry = new EqualsExpression("genre", "poetry");
        assertTrue(new AndExpression(tolkien, new EqualsExpression("genre", "fantasy")).interpret(book));
        assertFalse(new AndExpression(tolkien, poetry).interpret(book));
    }

    @Test
    void deveInterpretarOr() {
        Expression tolkien = new EqualsExpression("author", "tolkien");
        Expression poetry = new EqualsExpression("genre", "poetry");
        assertTrue(new OrExpression(poetry, tolkien).interpret(book));
        assertFalse(new OrExpression(poetry, new EqualsExpression("author", "herbert")).interpret(book));
    }

    @Test
    void deveInterpretarNot() {
        assertTrue(new NotExpression(new EqualsExpression("genre", "poetry")).interpret(book));
        assertFalse(new NotExpression(new EqualsExpression("genre", "fantasy")).interpret(book));
    }
}
