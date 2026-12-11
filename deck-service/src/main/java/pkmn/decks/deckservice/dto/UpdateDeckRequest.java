package pkmn.decks.deckservice.dto;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record UpdateDeckRequest(
        @NotNull String name,
        List<Long> cardIds
){}