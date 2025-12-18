package pt.brunocosta.domain.mapper;

import org.mapstruct.Mapper;
import pt.brunocosta.domain.model.Section;
import pt.brunocosta.dtos.SectionDto;

import java.util.List;

@Mapper(componentModel = "spring", uses = {OptionMapper.class})
public interface SectionMapper {

    SectionDto toDto(Section section);

    Section toEntity(SectionDto dto);

    List<SectionDto> toDtoList(List<Section> sections);

    List<Section> toEntityList(List<SectionDto> dtos);
}

