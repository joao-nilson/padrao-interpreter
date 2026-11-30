package padroescomportamentais.searchfilter;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CatalogTest {

    private Catalog catalog = new Catalog(
            new Book("The Hobbit", "Tolkien", 1937, "fantasy"),
            new Book("The Lord of the Rings", "Tolkien", 1954, "fantasy"),
            new Book("The Adventures of Tom Bombadil", "Tolkien", 1962, "poetry"),
            new Book("Dune", "Herbert", 1965, "scifi"),
            new Book("Neuromancer", "Gibson", 1984, "scifi")
    );

    private List<String> titles(String query) {
        List<String> titles = new ArrayList<>();
        for (Book book : catalog.search(query)) {
            titles.add(book.getTitle());
        }
        return titles;
    }

    @Test
    void deveFiltrarPorAutorAnoENegacaoDeGenero() {
        assertEquals(List.of("The Lord of the Rings"),
                titles("author:tolkien AND year>1950 NOT genre:poetry"));
    }

    @Test
    void deveFiltrarPorIgualdadeIgnorandoCaixa() {
        assertEquals(List.of("Dune"), titles("author:HERBERT"));
    }

    @Test
    void deveFiltrarPorMaiorQue() {
        assertEquals(List.of("Dune", "Neuromancer"), titles("year>1963"));
    }

    @Test
    void deveFiltrarPorMenorQue() {
        assertEquals(List.of("The Hobbit"), titles("year<1950"));
    }

    @Test
    void deveFiltrarComOr() {
        assertEquals(List.of("Dune", "Neuromancer"), titles("author:herbert OR author:gibson"));
    }

    @Test
    void deveFiltrarComNot() {
        assertEquals(List.of("Dune", "Neuromancer"), titles("NOT author:tolkien"));
    }

    @Test
    void deveAplicarAndAntesDeOr() {
        assertEquals(List.of("Dune", "Neuromancer"), titles("author:herbert OR author:gibson AND year>1980"));
        assertEquals(List.of("Dune"), titles("author:herbert OR author:gibson AND year<1980"));
    }

    @Test
    void deveAceitarAndExplicitoEImplicito() {
        assertEquals(titles("genre:scifi AND year>1970"), titles("genre:scifi year>1970"));
        assertEquals(List.of("Neuromancer"), titles("genre:scifi year>1970"));
    }

    @Test
    void deveRetornarListaVaziaQuandoNadaCorresponde() {
        assertTrue(titles("author:asimov").isEmpty());
    }

    @Test
    void deveRetornarExcecaoConsultaVazia() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> catalog.search("  "));
        assertEquals("Empty query", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoTermoInvalido() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> catalog.search("tolkien"));
        assertEquals("Invalid term: tolkien", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoOperadorSemOperando() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> catalog.search("author:tolkien AND"));
        assertEquals("Unexpected end of query", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoOperadorNoInicio() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> catalog.search("OR author:tolkien"));
        assertEquals("Invalid term: OR", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoCampoDesconhecido() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> catalog.search("publisher:penguin"));
        assertEquals("Unknown field: publisher", e.getMessage());
    }
}
