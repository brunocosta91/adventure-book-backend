package pt.brunocosta.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.brunocosta.domain.enums.Difficulty;
import pt.brunocosta.domain.model.Book;
import pt.brunocosta.validators.BookValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class BookLibraryServiceInMemoryTest {

  private BookLibraryServiceInMemory bookLibraryService;
  private BookValidator bookValidator;
  private Book book1;
  private Book book2;
  private Book book3;

  @BeforeEach
  void setUp() {
    bookValidator = new BookValidator();
    bookLibraryService = new BookLibraryServiceInMemory(bookValidator);

    book1 = new Book();
    book1.id = "1";
    book1.title = "Dragon Quest";
    book1.author = "John Doe";
    book1.difficulty = Difficulty.EASY;
    book1.sections = new ArrayList<>();

    book2 = new Book();
    book2.id = "2";
    book2.title = "The Prisoner";
    book2.author = "Jane Smith";
    book2.difficulty = Difficulty.MEDIUM;
    book2.sections = new ArrayList<>();

    book3 = new Book();
    book3.id = "3";
    book3.title = "Crystal Caverns";
    book3.author = "John Doe";
    book3.difficulty = Difficulty.HARD;
    book3.sections = new ArrayList<>();
  }

  @Test
  void testConstructorWithEmptyList() {
    BookLibraryServiceInMemory service = new BookLibraryServiceInMemory(bookValidator);
    List<Book> books = service.findAllBooks();
    assertTrue(books.isEmpty());
  }

  @Test
  void testConstructorWithPreloadedBooks() {
    List<Book> preloadedBooks = List.of(book1, book2);
    BookLibraryServiceInMemory service = new BookLibraryServiceInMemory(bookValidator, preloadedBooks);

    List<Book> books = service.findAllBooks();
    assertEquals(2, books.size());
    assertTrue(books.contains(book1));
    assertTrue(books.contains(book2));
  }

  @Test
  void testSetBooks() {
    List<Book> newBooks = List.of(book1, book2, book3);
    bookLibraryService.setBooks(newBooks);

    List<Book> books = bookLibraryService.findAllBooks();
    assertEquals(3, books.size());
  }

  @Test
  void testAddBook() {
    boolean added = bookLibraryService.addBook(book1);

    assertTrue(added);
    assertEquals(1, bookLibraryService.findAllBooks().size());
    assertTrue(bookLibraryService.findAllBooks().contains(book1));
  }

  @Test
  void testAddMultipleBooks() {
    bookLibraryService.addBook(book1);
    bookLibraryService.addBook(book2);
    bookLibraryService.addBook(book3);

    List<Book> books = bookLibraryService.findAllBooks();
    assertEquals(3, books.size());
  }

  @Test
  void testFindById_Found() {
    bookLibraryService.addBook(book1);
    bookLibraryService.addBook(book2);

    Optional<Book> result = bookLibraryService.findById("1");

    assertTrue(result.isPresent());
    assertEquals("Dragon Quest", result.get().title);
  }

  @Test
  void testFindById_NotFound() {
    bookLibraryService.addBook(book1);

    Optional<Book> result = bookLibraryService.findById("999");

    assertFalse(result.isPresent());
  }

  @Test
  void testFindById_NullId() {
    Book bookWithNullId = new Book();
    bookWithNullId.id = null;
    bookWithNullId.title = "No ID Book";
    bookLibraryService.addBook(bookWithNullId);

    Optional<Book> result = bookLibraryService.findById(null);

    assertFalse(result.isPresent());
  }

  @Test
  void testFindAllBooks() {
    bookLibraryService.addBook(book1);
    bookLibraryService.addBook(book2);
    bookLibraryService.addBook(book3);

    List<Book> books = bookLibraryService.findAllBooks();

    assertEquals(3, books.size());
    assertTrue(books.contains(book1));
    assertTrue(books.contains(book2));
    assertTrue(books.contains(book3));
  }

  @Test
  void testFindAllBooks_ReturnsImmutableCopy() {
    bookLibraryService.addBook(book1);

    List<Book> books = bookLibraryService.findAllBooks();

    // Verify that modifying the returned list doesn't affect the internal state
    assertThrows(UnsupportedOperationException.class, () -> books.add(book2));
  }

  @Test
  void testFindAllBooksByDifficultyAndWithText_FilterByDifficulty() {
    bookLibraryService.addBook(book1);
    bookLibraryService.addBook(book2);
    bookLibraryService.addBook(book3);

    List<Book> easyBooks = bookLibraryService.findAllBooksByDifficultyAndWithText(Difficulty.EASY, null);

    assertEquals(1, easyBooks.size());
    assertEquals("Dragon Quest", easyBooks.get(0).title);
  }

  @Test
  void testFindAllBooksByDifficultyAndWithText_FilterByText() {
    bookLibraryService.addBook(book1);
    bookLibraryService.addBook(book2);
    bookLibraryService.addBook(book3);

    List<Book> booksWithDragon = bookLibraryService.findAllBooksByDifficultyAndWithText(null, "Dragon");

    assertEquals(1, booksWithDragon.size());
    assertEquals("Dragon Quest", booksWithDragon.get(0).title);
  }

  @Test
  void testFindAllBooksByDifficultyAndWithText_FilterByAuthor() {
    bookLibraryService.addBook(book1);
    bookLibraryService.addBook(book2);
    bookLibraryService.addBook(book3);

    List<Book> booksByJohnDoe = bookLibraryService.findAllBooksByDifficultyAndWithText(null, "John");

    assertEquals(2, booksByJohnDoe.size());
  }

  @Test
  void testFindAllBooksByDifficultyAndWithText_FilterByBoth() {
    bookLibraryService.addBook(book1);
    bookLibraryService.addBook(book2);
    bookLibraryService.addBook(book3);

    List<Book> filteredBooks = bookLibraryService.findAllBooksByDifficultyAndWithText(Difficulty.HARD, "John");

    assertEquals(1, filteredBooks.size());
    assertEquals("Crystal Caverns", filteredBooks.get(0).title);
  }

  @Test
  void testFindAllBooksByDifficultyAndWithText_NoFilters() {
    bookLibraryService.addBook(book1);
    bookLibraryService.addBook(book2);
    bookLibraryService.addBook(book3);

    List<Book> allBooks = bookLibraryService.findAllBooksByDifficultyAndWithText(null, null);

    assertEquals(3, allBooks.size());
  }

  @Test
  void testFindAllBooksByDifficultyAndWithText_NoMatches() {
    bookLibraryService.addBook(book1);
    bookLibraryService.addBook(book2);

    List<Book> noBooks = bookLibraryService.findAllBooksByDifficultyAndWithText(Difficulty.HARD, "Nonexistent");

    assertTrue(noBooks.isEmpty());
  }

  @Test
  void testFindAllBooksByDifficultyAndWithText_CaseInsensitiveText() {
    bookLibraryService.addBook(book1);

    List<Book> booksUpperCase = bookLibraryService.findAllBooksByDifficultyAndWithText(null, "DRAGON");
    List<Book> booksLowerCase = bookLibraryService.findAllBooksByDifficultyAndWithText(null, "dragon");

    assertEquals(1, booksUpperCase.size());
    assertEquals(1, booksLowerCase.size());
  }
}

