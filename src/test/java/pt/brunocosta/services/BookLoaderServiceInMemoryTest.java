package pt.brunocosta.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pt.brunocosta.domain.enums.Difficulty;
import pt.brunocosta.domain.model.Book;
import pt.brunocosta.exceptions.InvalidBookDataException;
import pt.brunocosta.exceptions.InvalidBookJsonFormatException;
import pt.brunocosta.validators.BookValidator;

import java.util.ArrayList;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookLoaderServiceInMemoryTest {

  @Mock
  private BookLibraryService bookLibraryService;

  @Mock
  private BookValidator bookValidator;

  private ObjectMapper objectMapper;

  @InjectMocks
  private BookLoaderServiceInMemory bookLoaderService;

  @BeforeEach
  void setUp() {
    objectMapper = new ObjectMapper();
    bookLoaderService = new BookLoaderServiceInMemory(bookLibraryService, bookValidator, objectMapper);
  }

  @Test
  void testLoadBook_ValidJson() throws Exception {
    String json = """
        {
          "title": "Dragon Quest",
          "author": "John Doe",
          "difficulty": "EASY",
          "sections": []
        }
        """;

    when(bookValidator.isValid(any(Book.class))).thenReturn(true);
    when(bookLibraryService.addBook(any(Book.class))).thenReturn(true);

    assertDoesNotThrow(() -> bookLoaderService.loadBook(json));

    ArgumentCaptor<Book> bookCaptor = ArgumentCaptor.forClass(Book.class);
    verify(bookLibraryService, times(1)).addBook(bookCaptor.capture());

    Book capturedBook = bookCaptor.getValue();
    assertNotNull(capturedBook.id);
    assertEquals("Dragon Quest", capturedBook.title);
    assertEquals("John Doe", capturedBook.author);
    assertEquals(Difficulty.EASY, capturedBook.difficulty);
  }

  @Test
  void testLoadBook_InvalidBookData() throws Exception {
    String json = """
        {
          "title": "",
          "author": "John Doe",
          "difficulty": "EASY",
          "sections": []
        }
        """;

    when(bookValidator.isValid(any(Book.class))).thenReturn(false);

    InvalidBookDataException exception = assertThrows( InvalidBookDataException.class, () ->
        bookLoaderService.loadBook(json)
    );

    assertEquals("Book object data is not valid", exception.getMessage());
    verify(bookLibraryService, never()).addBook(any());
  }

  @Test
  void testLoadBook_InvalidJson() {
    String invalidJson = "{ invalid json }";

    assertThrows(
        InvalidBookJsonFormatException.class,
        () -> bookLoaderService.loadBook(invalidJson)
    );

    verify(bookLibraryService, never()).addBook(any());
  }

  @Test
  void testLoadBook_EmptyJson() {
    String emptyJson = "";

    assertThrows(
        InvalidBookJsonFormatException.class,
        () -> bookLoaderService.loadBook(emptyJson)
    );
  }

  @Test
  void testLoadBook_GeneratesUniqueId() throws Exception {
    String json = """
        {
          "title": "Test Book",
          "author": "Test Author",
          "difficulty": "MEDIUM",
          "sections": []
        }
        """;

    when(bookValidator.isValid(any(Book.class))).thenReturn(true);
    when(bookLibraryService.addBook(any(Book.class))).thenReturn(true);

    bookLoaderService.loadBook(json);
    bookLoaderService.loadBook(json);

    ArgumentCaptor<Book> bookCaptor = ArgumentCaptor.forClass(Book.class);
    verify(bookLibraryService, times(2)).addBook(bookCaptor.capture());

    String firstId = bookCaptor.getAllValues().get(0).id;
    String secondId = bookCaptor.getAllValues().get(1).id;

    assertNotNull(firstId);
    assertNotNull(secondId);
    assertNotEquals(firstId, secondId, "Each book should have a unique ID");
  }

  @Test
  void testLoadBook_WithCompleteData() throws Exception {
    String json = """
        {
          "title": "Complete Adventure",
          "author": "Jane Smith",
          "difficulty": "HARD",
          "sections": [
            {
              "id": "1",
              "text": "You enter a dark cave",
              "type": "BEGIN",
              "options": []
            }
          ]
        }
        """;

    when(bookValidator.isValid(any(Book.class))).thenReturn(true);
    when(bookLibraryService.addBook(any(Book.class))).thenReturn(true);

    assertDoesNotThrow(() -> bookLoaderService.loadBook(json));

    ArgumentCaptor<Book> bookCaptor = ArgumentCaptor.forClass(Book.class);
    verify(bookLibraryService, times(1)).addBook(bookCaptor.capture());

    Book capturedBook = bookCaptor.getValue();
    assertNotNull(capturedBook.sections);
    assertEquals(1, capturedBook.sections.size());
  }
}

