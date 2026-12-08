package pkmn.decks.deckservice.entities;

import jakarta.persistence.*;

@Entity
public class CardSnapshot {

    @Id
    private Long id;
    private String name;

    public CardSnapshot() {
    }

    public CardSnapshot(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
