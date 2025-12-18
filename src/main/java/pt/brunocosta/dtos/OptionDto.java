package pt.brunocosta.dtos;

public record OptionDto(
    String description,
    String gotoId,
    ConsequenceDto consequence
) {
}

