package pkmn.decks.deckservice.exception;

import pkmn.decks.deckservice.entities.DeckSlot;

public class MaxCopiesExceededException extends RuntimeException {

    private final Long deckId;
    private final Long cardId;
    private final int requestedAmount;

    public MaxCopiesExceededException(Long deckId, Long cardId, int requestedAmount) {
        super("Card " + cardId + " included " + requestedAmount + " times" + (deckId != null ? " in deck " + deckId : "")
                + " (max " + DeckSlot.MAX_COPIES_PER_DECK + ")");
        this.deckId = deckId;
        this.cardId = cardId;
        this.requestedAmount = requestedAmount;
    }

    public Long getCardId() { return cardId; }
    public Long getDeckId() { return deckId; }
    public int getRequestedAmount() { return requestedAmount; }
}
