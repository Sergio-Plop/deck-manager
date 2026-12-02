package pkmn.decks.deckmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import pkmn.decks.deckmanager.entities.Deck;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class CardDTO {

    private Long id;

    @NotBlank
    @Size(max = 100)
    private String name;

    public CardDTO(String name, Long id) {
        this.name = name;
        this.id = id;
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
