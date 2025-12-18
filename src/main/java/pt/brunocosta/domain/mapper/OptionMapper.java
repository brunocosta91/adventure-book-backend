package pt.brunocosta.domain.mapper;

import org.mapstruct.Mapper;
import pt.brunocosta.domain.model.Option;
import pt.brunocosta.dtos.OptionDto;

@Mapper(componentModel = "spring", uses = {ConsequenceMapper.class})
public interface OptionMapper {

    OptionDto toDto(Option option);

    Option toEntity(OptionDto dto);
}

