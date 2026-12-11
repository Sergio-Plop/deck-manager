package pkmn.decks.cardservice.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ExceptionDetails(
        String errorCode,
        String message,
        Long cardId,
        Map<String, String> fieldErrors
) {}
