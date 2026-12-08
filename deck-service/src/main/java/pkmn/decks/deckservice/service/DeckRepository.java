package pkmn.decks.deckservice.service;

import org.springframework.data.jpa.repository.JpaRepository;
import pkmn.decks.deckservice.entities.Deck;

public interface DeckRepository extends JpaRepository<Deck, Long> {
}
