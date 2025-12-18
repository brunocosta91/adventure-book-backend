package pt.brunocosta.dtos;

import pt.brunocosta.domain.enums.Difficulty;

import java.util.List;

public record BookDto(
    String id,
    String title,
    String author,
    Difficulty difficulty,
    List<SectionDto> sections
) {
}

