package pt.brunocosta.dtos;

import pt.brunocosta.domain.enums.ConsequenceType;

public record ConsequenceDto(
    ConsequenceType type,
    String value,
    String text
) {
}

