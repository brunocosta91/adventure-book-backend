package pt.brunocosta.dtos;

import pt.brunocosta.domain.enums.Difficulty;

public record BookFilterRequestDto(
    String text,
    Difficulty difficulty
) {}

