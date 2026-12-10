package pkmn.decks.deckservice.dto;

import jakarta.validation.constraints.NotNull;
import pkmn.decks.deckservice.entities.Deck;

import java.util.List;

public record CreateDeckRequest(
        @NotNull String name,
        List<Long> cardIds
){}