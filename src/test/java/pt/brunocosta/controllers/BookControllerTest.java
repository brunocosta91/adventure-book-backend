package pt.brunocosta.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import pt.brunocosta.domain.enums.Difficulty;
import pt.brunocosta.domain.mapper.BookMapper;
import pt.brunocosta.domain.model.Book;
import pt.brunocosta.dtos.BookDto;
import pt.brunocosta.dtos.BookFilterRequestDto;
import pt.brunocosta.dtos.BookSummaryDto;
import pt.brunocosta.services.BookLibraryService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookControllerTest {

  @Mock
  private BookLibraryService bookLibraryService;

  @Mock
  private BookMapper bookMapper;

  @InjectMocks
  private BookController bookController;

  private Book book1;
  private Book book2;
  private BookSummaryDto summaryDto1;
  private BookSummaryDto summaryDto2;
  private BookDto bookDto1;

  @BeforeEach
  void setUp() {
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

    summaryDto1 = new BookSummaryDto("1", "Dragon Quest", "John Doe", Difficulty.EASY);
    summaryDto2 = new BookSummaryDto("2", "The Prisoner", "Jane Smith", Difficulty.MEDIUM);

    bookDto1 = new BookDto("1", "Dragon Quest", "John Doe", Difficulty.EASY, new ArrayList<>());
  }

  @Test
  void testList_ReturnsAllBooks() {
    List<Book> books = List.of(book1, book2);
    List<BookSummaryDto> summaryDtos = List.of(summaryDto1, summaryDto2);

    when(bookLibraryService.findAllBooks()).thenReturn(books);
    when(bookMapper.toDtoList(books)).thenReturn(summaryDtos);

    ResponseEntity<List<BookSummaryDto>> response = bookController.list();

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertNotNull(response.getBody());
    assertEquals(2, response.getBody().size());
    assertEquals(summaryDto1, response.getBody().get(0));
    assertEquals(summaryDto2, response.getBody().get(1));

    verify(bookLibraryService, times(1)).findAllBooks();
    verify(bookMapper, times(1)).toDtoList(books);
  }

  @Test
  void testList_EmptyLibrary() {
    List<Book> emptyBooks = List.of();
    List<BookSummaryDto> emptyDtos = List.of();

    when(bookLibraryService.findAllBooks()).thenReturn(emptyBooks);
    when(bookMapper.toDtoList(emptyBooks)).thenReturn(emptyDtos);

    ResponseEntity<List<BookSummaryDto>> response = bookController.list();

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertNotNull(response.getBody());
    assertTrue(response.getBody().isEmpty());
  }

  @Test
  void testGetBookById_Found() {
    when(bookLibraryService.findById("1")).thenReturn(Optional.of(book1));
    when(bookMapper.toBookDto(book1)).thenReturn(bookDto1);

    ResponseEntity<BookDto> response = bookController.getBookById("1");

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertNotNull(response.getBody());
    assertEquals(bookDto1, response.getBody());
    assertEquals("Dragon Quest", response.getBody().title());

    verify(bookLibraryService, times(1)).findById("1");
    verify(bookMapper, times(1)).toBookDto(book1);
  }

  @Test
  void testGetBookById_NotFound() {
    when(bookLibraryService.findById("999")).thenReturn(Optional.empty());

    ResponseEntity<BookDto> response = bookController.getBookById("999");

    assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    assertNull(response.getBody());

    verify(bookLibraryService, times(1)).findById("999");
    verify(bookMapper, never()).toBookDto(any());
  }

  @Test
  void testFilterBooks_WithDifficultyFilter() {
    BookFilterRequestDto filter = new BookFilterRequestDto(null, Difficulty.EASY);
    List<Book> filteredBooks = List.of(book1);
    List<BookSummaryDto> filteredDtos = List.of(summaryDto1);

    when(bookLibraryService.findAllBooksByDifficultyAndWithText(Difficulty.EASY, null))
        .thenReturn(filteredBooks);
    when(bookMapper.toDtoList(filteredBooks)).thenReturn(filteredDtos);

    ResponseEntity<List<BookSummaryDto>> response = bookController.filterBooks(filter);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertNotNull(response.getBody());
    assertEquals(1, response.getBody().size());
    assertEquals(summaryDto1, response.getBody().get(0));

    verify(bookLibraryService, times(1))
        .findAllBooksByDifficultyAndWithText(Difficulty.EASY, null);
  }

  @Test
  void testFilterBooks_WithTextFilter() {
    BookFilterRequestDto filter = new BookFilterRequestDto("Dragon", null);
    List<Book> filteredBooks = List.of(book1);
    List<BookSummaryDto> filteredDtos = List.of(summaryDto1);

    when(bookLibraryService.findAllBooksByDifficultyAndWithText(null, "Dragon"))
        .thenReturn(filteredBooks);
    when(bookMapper.toDtoList(filteredBooks)).thenReturn(filteredDtos);

    ResponseEntity<List<BookSummaryDto>> response = bookController.filterBooks(filter);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertNotNull(response.getBody());
    assertEquals(1, response.getBody().size());

    verify(bookLibraryService, times(1))
        .findAllBooksByDifficultyAndWithText(null, "Dragon");
  }

  @Test
  void testFilterBooks_WithBothFilters() {
    BookFilterRequestDto filter = new BookFilterRequestDto("Dragon", Difficulty.EASY);
    List<Book> filteredBooks = List.of(book1);
    List<BookSummaryDto> filteredDtos = List.of(summaryDto1);

    when(bookLibraryService.findAllBooksByDifficultyAndWithText(Difficulty.EASY, "Dragon"))
        .thenReturn(filteredBooks);
    when(bookMapper.toDtoList(filteredBooks)).thenReturn(filteredDtos);

    ResponseEntity<List<BookSummaryDto>> response = bookController.filterBooks(filter);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertNotNull(response.getBody());
    assertEquals(1, response.getBody().size());

    verify(bookLibraryService, times(1))
        .findAllBooksByDifficultyAndWithText(Difficulty.EASY, "Dragon");
  }

  @Test
  void testFilterBooks_NoFilters() {
    BookFilterRequestDto filter = new BookFilterRequestDto(null, null);
    List<Book> allBooks = List.of(book1, book2);
    List<BookSummaryDto> allDtos = List.of(summaryDto1, summaryDto2);

    when(bookLibraryService.findAllBooksByDifficultyAndWithText(null, null))
        .thenReturn(allBooks);
    when(bookMapper.toDtoList(allBooks)).thenReturn(allDtos);

    ResponseEntity<List<BookSummaryDto>> response = bookController.filterBooks(filter);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertNotNull(response.getBody());
    assertEquals(2, response.getBody().size());
  }

  @Test
  void testFilterBooks_NoResults() {
    BookFilterRequestDto filter = new BookFilterRequestDto("Nonexistent", Difficulty.HARD);
    List<Book> emptyBooks = List.of();
    List<BookSummaryDto> emptyDtos = List.of();

    when(bookLibraryService.findAllBooksByDifficultyAndWithText(Difficulty.HARD, "Nonexistent"))
        .thenReturn(emptyBooks);
    when(bookMapper.toDtoList(emptyBooks)).thenReturn(emptyDtos);

    ResponseEntity<List<BookSummaryDto>> response = bookController.filterBooks(filter);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertNotNull(response.getBody());
    assertTrue(response.getBody().isEmpty());
  }
}

