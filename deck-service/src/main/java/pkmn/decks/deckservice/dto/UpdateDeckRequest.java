package pkmn.decks.deckservice.dto;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record UpdateDeckRequest(
        @NotNull Long id,
        @NotNull String name,
        List<Long> cardIds
){}