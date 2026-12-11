package pkmn.decks.deckservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class DeckNotFoundException extends RuntimeException {

    private final Long deckId;

    public DeckNotFoundException(Long deckId) {
        super("Deck not found: " + deckId);
        this.deckId = deckId;
    }

    public Long getDeckId() { return deckId; }
}
