package pkmn.decks.cardservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import pkmn.decks.cardservice.entities.Card;

import java.util.Set;

public record CardRequest(
        @NotBlank @Size(max = 100) String name,
        @NotBlank String cardType,
        @NotBlank String elementType,
        @Min(0) int hp,
        String ability,
        Set<String> keywords,
        Set<Long> relatedCardIds
) {
    public Card toCard() {
        Card card = new Card();
        card.setName(name);
        card.setCardType(cardType);
        card.setElementType(elementType);
        card.setHP(hp);
        card.setAbility(ability);
        card.setKeywords(keywords);
        card.setRelatedCardIds(relatedCardIds);
        return card;
    }
}
