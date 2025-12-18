package pt.brunocosta.dtos;

import pt.brunocosta.domain.enums.SectionType;

import java.util.List;

public record SectionDto(
    String id,
    String text,
    SectionType type,
    List<OptionDto> options
) {
}

