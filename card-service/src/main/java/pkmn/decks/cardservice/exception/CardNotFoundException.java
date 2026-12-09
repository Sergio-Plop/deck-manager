package pkmn.decks.cardservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class CardNotFoundException extends RuntimeException {

    private final Long cardId;

    public CardNotFoundException(Long cardId) {
        super("Card not found: " + cardId);
        this.cardId = cardId;
    }

    public Long getCardId() { return cardId; }
}
