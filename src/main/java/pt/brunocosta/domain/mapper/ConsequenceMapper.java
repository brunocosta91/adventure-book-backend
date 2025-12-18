package pt.brunocosta.domain.mapper;

import org.mapstruct.Mapper;
import pt.brunocosta.domain.model.Consequence;
import pt.brunocosta.dtos.ConsequenceDto;

@Mapper(componentModel = "spring")
public interface ConsequenceMapper {

    ConsequenceDto toDto(Consequence consequence);

    Consequence toEntity(ConsequenceDto dto);
}

