package pkmn.decks.deckmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import pkmn.decks.deckmanager.entities.Deck;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class DeckDTO {

    private Long id;

    @NotBlank
    @Size(max = 100)
    private String name;

    private List<Long> cardIds;

    public DeckDTO(Long id, String name, List<Long> cardIds) {
        this.name = name;
        this.cardIds = cardIds;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Long> getCardIds() {
        return cardIds;
    }

    public void setCardIds(List<Long> cardIds) {
        this.cardIds = cardIds;
    }

    public static DeckDTO convertDeck (Deck deck) {

        return new DeckDTO(
                deck.getId(),
                deck.getName(),
                deck.getSlots().stream()
                        .flatMap(slot -> Collections.nCopies(slot.getQuantity(), slot.getCard().getId())
                        .stream()).collect(Collectors.toList())
        );
    }
}
