package padroescomportamentais.searchfilter;

import java.util.ArrayList;
import java.util.List;

public class Catalog {

    private List<Book> books = new ArrayList<>();

    public Catalog(Book... books) {
        for (Book book : books) {
            this.books.add(book);
        }
    }

    public List<Book> search(String query) {
        Expression filter = QueryParser.parse(query);
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (filter.interpret(book)) {
                result.add(book);
            }
        }
        return result;
    }
}
