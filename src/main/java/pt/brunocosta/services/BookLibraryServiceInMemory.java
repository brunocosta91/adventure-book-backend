package pt.brunocosta.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pt.brunocosta.domain.enums.Difficulty;
import pt.brunocosta.domain.model.Book;
import pt.brunocosta.validators.BookValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookLibraryServiceInMemory implements BookLibraryService {

  private final BookValidator bookValidator;
  private List<Book> books;

  @Autowired
  public BookLibraryServiceInMemory( BookValidator bookValidator ) {
    this( bookValidator, new ArrayList<>() );
  }

  public BookLibraryServiceInMemory( BookValidator bookValidator, List<Book> books ) {
    this.bookValidator = bookValidator;
    this.books = books;
  }

  @Override
  public void setBooks( List<Book> books ) {
    this.books = books;
  }

  @Override
  public boolean addBook( Book book ) {
    return this.books.add( book );
  }

  @Override
  public Optional<Book> findById( String id ) {
    return books.stream()
        .filter( book -> book.id != null && book.id.equals( id ) )
        .findFirst();
  }

  @Override
  public List<Book> findAllBooks() {
    return List.copyOf(books);
  }

  @Override
  public List<Book> findAllBooksByDifficultyAndWithText( Difficulty difficulty, String text ) {
    return books.stream()
        .filter(book -> text == null || bookValidator.hasText( book, text ) )
        .filter( book -> difficulty == null || book.difficulty == difficulty  )
        .toList();
  }

}
