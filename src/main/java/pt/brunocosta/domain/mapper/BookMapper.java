package pt.brunocosta.domain.mapper;

import org.mapstruct.Mapper;
import pt.brunocosta.domain.model.Book;
import pt.brunocosta.dtos.BookDto;
import pt.brunocosta.dtos.BookSummaryDto;

import java.util.List;

@Mapper(componentModel = "spring", uses = {SectionMapper.class})
public interface BookMapper {

    BookSummaryDto toDto(Book book);

    List<BookSummaryDto> toDtoList(List<Book> books);

    BookDto toBookDto(Book book);

    Book toEntity(BookDto dto);
}

