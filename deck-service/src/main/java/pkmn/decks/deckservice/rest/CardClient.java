package pkmn.decks.deckservice.rest;

import pkmn.decks.deckservice.dto.CardDTO;

public interface CardClient {
    public CardDTO fetchCard(Long id);
}
