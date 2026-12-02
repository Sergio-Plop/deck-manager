package pkmn.decks.deckmanager.service;

import org.springframework.data.jpa.repository.JpaRepository;
import pkmn.decks.deckmanager.entities.Deck;

public interface DeckRepository extends JpaRepository<Deck, Long> {
}
