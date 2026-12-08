package pkmn.decks.deckservice.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;

@Entity
@Table(
        uniqueConstraints = @UniqueConstraint(
                name = "cfk_deck_card",
                columnNames = {"deck_id", "card_id"}
        )
)
public class DeckSlot {

    public static final int MAX_COPIES_PER_DECK = 2;

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "deck_id", nullable = false)
    private Deck deck;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "card_id", nullable = false)
    private CardSnapshot card;

    @Max(2)
    private int quantity;
    
    public DeckSlot() {
    }

    public DeckSlot(Deck deck, CardSnapshot card, int quantity) {
        this.deck = deck;
        this.card = card;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public Deck getDeck() {
        return deck;
    }

    public void setDeck(Deck deck) {
        this.deck = deck;
    }

    public CardSnapshot getCard() {
        return card;
    }

    public void setCard(CardSnapshot card) {
        this.card = card;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
