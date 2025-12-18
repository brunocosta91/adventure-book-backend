package pt.brunocosta.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import pt.brunocosta.domain.model.Book;
import pt.brunocosta.exceptions.InvalidBookDataException;
import pt.brunocosta.exceptions.InvalidBookJsonFormatException;
import pt.brunocosta.validators.BookValidator;

import java.util.UUID;

@Service
public class BookLoaderServiceInMemory implements BookLoaderService {

  private final ObjectMapper objectMapper;
  private final BookLibraryService bookLibraryService;
  private final BookValidator bookValidator;

  public BookLoaderServiceInMemory(
      BookLibraryService bookLibraryService, BookValidator bookValidator, ObjectMapper objectMapper ) {

    this.bookLibraryService = bookLibraryService;
    this.objectMapper = objectMapper;
    this.bookValidator = bookValidator;
  }

  @Override
  public void loadBook( String json ) {
    Book book;
    try {
      book = objectMapper.readValue(json, Book.class);
      book.id = UUID.randomUUID().toString();
    } catch (Exception e) {
      throw new InvalidBookJsonFormatException( "Error converting JSON string to Book object", e);
    }

    if( !bookValidator.isValid( book ) ){
      throw new InvalidBookDataException( "Book object data is not valid" );
    }

    this.bookLibraryService.addBook( book );
  }
}
