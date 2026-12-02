package pkmn.decks.deckmanager.rest;

import pkmn.decks.deckmanager.dto.CardDTO;

public interface CardClient {
    public CardDTO fetchCard(Long id);
}
