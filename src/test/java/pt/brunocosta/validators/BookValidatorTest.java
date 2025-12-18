package pt.brunocosta.validators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.brunocosta.domain.enums.Difficulty;
import pt.brunocosta.domain.model.Book;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BookValidatorTest {

  private BookValidator bookValidator;
  private Book validBook;

  @BeforeEach
  void setUp() {
    bookValidator = new BookValidator();

    validBook = new Book();
    validBook.id = "1";
    validBook.title = "Valid Book Title";
    validBook.author = "Valid Author";
    validBook.difficulty = Difficulty.MEDIUM;
    validBook.sections = new ArrayList<>();
  }

  @Test
  void testIsValid_ValidBook() {
    boolean result = bookValidator.isValid(validBook);

    assertTrue(result);
  }

  @Test
  void testIsValid_NullTitle() {
    validBook.title = null;

    boolean result = bookValidator.isValid(validBook);

    assertFalse(result);
  }

  @Test
  void testIsValid_EmptyTitle() {
    validBook.title = "";

    boolean result = bookValidator.isValid(validBook);

    assertFalse(result);
  }

  @Test
  void testIsValid_WhitespaceOnlyTitle() {
    validBook.title = "   ";

    boolean result = bookValidator.isValid(validBook);

    assertFalse(result);
  }

  @Test
  void testIsValid_NullAuthor() {
    validBook.author = null;

    boolean result = bookValidator.isValid(validBook);

    assertFalse(result);
  }

  @Test
  void testIsValid_EmptyAuthor() {
    validBook.author = "";

    boolean result = bookValidator.isValid(validBook);

    assertFalse(result);
  }

  @Test
  void testIsValid_WhitespaceOnlyAuthor() {
    validBook.author = "   ";

    boolean result = bookValidator.isValid(validBook);

    assertFalse(result);
  }

  @Test
  void testIsValid_NullDifficulty() {
    validBook.difficulty = null;

    boolean result = bookValidator.isValid(validBook);

    assertFalse(result);
  }

  @Test
  void testIsValid_NullSections() {
    validBook.sections = null;

    boolean result = bookValidator.isValid(validBook);

    assertFalse(result);
  }

  @Test
  void testIsValid_EmptySectionsList() {
    validBook.sections = new ArrayList<>();

    boolean result = bookValidator.isValid(validBook);

    assertTrue(result); // Empty list is still valid
  }

  @Test
  void testIsValid_AllFieldsInvalid() {
    validBook.title = null;
    validBook.author = null;
    validBook.difficulty = null;
    validBook.sections = null;

    boolean result = bookValidator.isValid(validBook);

    assertFalse(result);
  }

  @Test
  void testIsValid_WithAllDifficultyLevels() {
    for (Difficulty difficulty : Difficulty.values()) {
      validBook.difficulty = difficulty;
      boolean result = bookValidator.isValid(validBook);
      assertTrue(result, "Book should be valid with difficulty: " + difficulty);
    }
  }
}

