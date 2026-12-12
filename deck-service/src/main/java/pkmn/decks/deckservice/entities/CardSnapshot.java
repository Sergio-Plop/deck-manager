package pkmn.decks.deckservice.entities;

import jakarta.persistence.*;

@Entity
public class CardSnapshot {

    @Id
    private Long cardId;
    private String name;

    public CardSnapshot() {
    }

    public CardSnapshot(Long cardId, String name) {
        this.cardId = cardId;
        this.name = name;
    }

    public Long getCardId() {
        return cardId;
    }

    public void setCardId(Long cardId) {
        this.cardId = cardId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
