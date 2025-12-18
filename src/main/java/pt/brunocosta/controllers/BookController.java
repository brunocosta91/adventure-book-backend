package pt.brunocosta.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pt.brunocosta.domain.mapper.BookMapper;
import pt.brunocosta.domain.model.Book;
import pt.brunocosta.dtos.BookDto;
import pt.brunocosta.dtos.BookFilterRequestDto;
import pt.brunocosta.dtos.BookSummaryDto;
import pt.brunocosta.services.BookLibraryService;

import java.util.List;

@RestController
@RequestMapping( "/api/v1/books" )
@Tag(name = "Books", description = "Adventure book management API")
public class BookController {

  private final BookLibraryService catalog;
  private final BookMapper bookMapper;

  public BookController( BookLibraryService catalog, BookMapper bookMapper ) {
    this.catalog = catalog;
    this.bookMapper = bookMapper;
  }

  @GetMapping
  @Operation(summary = "Get all books", description = "Retrieve a list of all available adventure books with summary information")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Successfully retrieved list of books",
          content = @Content(mediaType = "application/json", schema = @Schema(implementation = BookSummaryDto.class)))
  })
  public ResponseEntity<List<BookSummaryDto>> list() {
    List<Book> books = catalog.findAllBooks();
    List<BookSummaryDto> bookSummaryDtoList = bookMapper.toDtoList( books );
    return ResponseEntity.ok( bookSummaryDtoList );
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get book by ID", description = "Retrieve detailed information about a specific adventure book including all sections and options")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Book found",
          content = @Content(mediaType = "application/json", schema = @Schema(implementation = BookDto.class))),
      @ApiResponse(responseCode = "404", description = "Book not found", content = @Content)
  })
  public ResponseEntity<BookDto> getBookById(
      @Parameter(description = "Unique identifier of the book", required = true)
      @PathVariable String id) {
    return catalog.findById( id )
        .map( bookMapper::toBookDto )
        .map( ResponseEntity::ok )
        .orElse( ResponseEntity.notFound().build() );
  }

  @PostMapping("/search")
  @Operation(summary = "Search books", description = "Filter adventure books by difficulty level and/or text content")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Successfully filtered books",
          content = @Content(mediaType = "application/json", schema = @Schema(implementation = BookSummaryDto.class)))
  })
  public ResponseEntity<List<BookSummaryDto>> filterBooks(
      @Parameter(description = "Filter criteria including difficulty and text search", required = true)
      @RequestBody BookFilterRequestDto filter) {
    List<Book> books = catalog.findAllBooksByDifficultyAndWithText( filter.difficulty(), filter.text() );
    List<BookSummaryDto> bookSummaryDtoList = bookMapper.toDtoList( books );
    return ResponseEntity.ok( bookSummaryDtoList );
  }
}
