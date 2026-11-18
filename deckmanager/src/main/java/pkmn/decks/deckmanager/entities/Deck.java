package pkmn.decks.deckmanager.entities;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import pkmn.decks.deckmanager.annotations.MaxDuplicates;

import java.util.List;

@Entity
public class Deck {

    @Id
    @GeneratedValue
    private Integer id;
    private String name;

    @NotNull
    @Size(max = 20)
    @MaxDuplicates
    @ElementCollection
    private List<CardSnapshot> cardSnapshotList;

    public Deck() {
    }

    public Deck(Integer id, String name, List<CardSnapshot> cardSnapshots) {
        this.id = id;
        this.name = name;
        this.cardSnapshotList = cardSnapshots;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<CardSnapshot> getCardList() {
        return cardSnapshotList;
    }

    public void setCardList(List<CardSnapshot> cardSnapshotList) {
        this.cardSnapshotList = cardSnapshotList;
    }
}
