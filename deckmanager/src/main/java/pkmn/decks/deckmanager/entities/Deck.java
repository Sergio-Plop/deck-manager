package pkmn.decks.deckmanager.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Deck {

    @Id
    @GeneratedValue
    private Long id;
    private String name;

    @OneToMany(
            mappedBy = "deck",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<DeckSlot> slots = new ArrayList<>();

    public Deck() {
    }

    public Deck(String name, List<DeckSlot> slots) {
        this.name = name;
        this.slots = slots;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<DeckSlot> getSlots() {
        return slots;
    }

    public void setSlots(List<DeckSlot> slots) {
        this.slots = slots;
    }

    public void addSlot(DeckSlot slot) {
        this.slots = slots;
    }
}
