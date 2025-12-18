package pt.brunocosta.dtos;

import pt.brunocosta.domain.enums.Difficulty;

public record BookSummaryDto(
    String id,
    String title,
    String author,
    Difficulty difficulty
) {}
