package pt.brunocosta.domain.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.brunocosta.domain.enums.Difficulty;
import pt.brunocosta.validators.BookValidator;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

  private Book book;
  private BookValidator bookValidator;

  @BeforeEach
  void setUp() {
    bookValidator = new BookValidator();
    book = new Book();
    book.id = "1";
    book.title = "The Dragon Quest Adventure";
    book.author = "John Smith";
    book.difficulty = Difficulty.MEDIUM;
    book.sections = new ArrayList<>();
  }

  @Test
  void testHasText_TitleMatch() {
    boolean result = bookValidator.hasText(book, "Dragon");

    assertTrue(result);
  }

  @Test
  void testHasText_TitleMatchCaseInsensitive() {
    boolean result = bookValidator.hasText(book, "dragon");

    assertTrue(result);
  }

  @Test
  void testHasText_TitleMatchUpperCase() {
    boolean result = bookValidator.hasText(book, "DRAGON");

    assertTrue(result);
  }

  @Test
  void testHasText_AuthorMatch() {
    boolean result = bookValidator.hasText(book, "John");

    assertTrue(result);
  }

  @Test
  void testHasText_AuthorMatchCaseInsensitive() {
    boolean result = bookValidator.hasText(book, "john");

    assertTrue(result);
  }

  @Test
  void testHasText_AuthorMatchUpperCase() {
    boolean result = bookValidator.hasText(book, "SMITH");

    assertTrue(result);
  }

  @Test
  void testHasText_PartialTitleMatch() {
    boolean result = bookValidator.hasText(book, "Quest");

    assertTrue(result);
  }

  @Test
  void testHasText_PartialAuthorMatch() {
    boolean result = bookValidator.hasText(book, "Smith");

    assertTrue(result);
  }

  @Test
  void testHasText_NoMatch() {
    boolean result = bookValidator.hasText(book, "Vampire");

    assertFalse(result);
  }

  @Test
  void testHasText_NullTitle() {
    book.title = null;

    boolean result = bookValidator.hasText(book, "Dragon");

    assertFalse(result);
  }

  @Test
  void testHasText_NullAuthor() {
    book.author = null;

    boolean result = bookValidator.hasText(book, "John");

    assertFalse(result);
  }

  @Test
  void testHasText_BothNull() {
    book.title = null;
    book.author = null;

    boolean result = bookValidator.hasText(book, "anything");

    assertFalse(result);
  }

  @Test
  void testHasText_EmptyString() {
    boolean result = bookValidator.hasText(book, "");

    assertTrue(result); // Empty string is contained in any string
  }

  @Test
  void testHasText_MatchInTitleNotAuthor() {
    book.author = "Jane Doe";

    boolean resultTitle = bookValidator.hasText(book, "Dragon");
    boolean resultAuthor = bookValidator.hasText(book, "Jane");

    assertTrue(resultTitle);
    assertTrue(resultAuthor);
  }

  @Test
  void testHasText_WhitespaceInSearchText() {
    boolean result = bookValidator.hasText(book, "Dragon Quest");

    assertTrue(result);
  }
}

