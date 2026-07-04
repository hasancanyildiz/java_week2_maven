import com.library.src.Book;
import com.library.src.BookRepository;
import com.library.src.LibraryData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BookRepositoryTest {

    private BookRepository repo;
    private List<Book> books;

    @BeforeEach
    void setUp() {
        repo = BookRepository.getInstance();
        books = LibraryData.creatSempleBooks();
    }

    @Test
    void findByTitle_shouldReturnBook_whenBookExists() {
        var result = repo.findByTitle(books, "Dune");
        assertTrue(result.isPresent());
        assertEquals("Dune", result.get().title());
    }

    @Test
    void findByTitle_shouldReturnEmpty_whenBookNotFound() {
        var result = repo.findByTitle(books, "Harry Potter");
        assertTrue(result.isEmpty());
    }

    @Test
    void findMostRecentBook_shouldReturnMartian() {
        var result = repo.findLatestBook(books);
        assertTrue(result.isPresent());
        assertEquals("The Martian", result.get().title());
    }

    @Test
    void findByAuthor_shouldReturnBook_whenAuthorExists() {
        var result = repo.findByAuthor(books, "Frank Herbert");
        assertTrue(result.isPresent());
        assertEquals("Frank Herbert", result.get().author());
    }
}