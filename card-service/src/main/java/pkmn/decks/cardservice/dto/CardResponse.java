package pkmn.decks.cardservice.dto;

import pkmn.decks.cardservice.entities.Card;

import java.util.Set;

public record CardResponse(
        Long id,
        String name,
        String cardType,
        String elementType,
        int hp,
        Set<String> keywords,
        Set<Long> relatedCardIds
) {
    public static CardResponse convertCard (Card card) {
        return new CardResponse(
                card.getId(),
                card.getName(),
                card.getCardType(),
                card.getElementType(),
                card.getHp(),
                card.getKeywords(),
                card.getRelatedCardIds()
        );
    }
}
