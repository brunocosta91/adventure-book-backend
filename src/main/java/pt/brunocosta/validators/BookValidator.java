package pt.brunocosta.validators;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import pt.brunocosta.domain.model.Book;

@Component
public class BookValidator {

  public boolean isValid( Book book ) {
    // FIXME: simple validation
    // This need future work to improve validation rules
    // At first sign seems all books are invalid
    return
        StringUtils.hasText( book.title ) &&
        StringUtils.hasText( book.author ) &&
        book.difficulty != null &&
        book.sections != null;
  }

  public boolean hasText( Book book, String text ) {
    if ( book.title != null && book.title.toLowerCase().contains( text.toLowerCase() ) ) {
      return true;
    }
    if ( book.author != null && book.author.toLowerCase().contains( text.toLowerCase() ) ) {
      return true;
    }

    return false;
  }

}
