package pt.brunocosta.services;

import pt.brunocosta.domain.enums.Difficulty;
import pt.brunocosta.domain.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookLibraryService {

  List<Book> findAllBooks();

  List<Book> findAllBooksByDifficultyAndWithText( Difficulty difficulty, String text );

  Optional<Book> findById( String id );

  void setBooks( List<Book> books );

  boolean addBook( Book book );
}
