package pkmn.decks.deckservice.dto;

import pkmn.decks.deckservice.entities.Deck;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public record DeckResponse(
        Long id,
        String name,
        List<Long> cardIds
) {
    public static DeckResponse convertDeck(Deck deck) {

        return new DeckResponse(
                deck.getId(),
                deck.getName(),
                deck.getSlots().stream()
                        .flatMap(slot -> Collections.nCopies(slot.getQuantity(), slot.getCard().getCardId())
                                .stream()).collect(Collectors.toList())
        );
    }
}