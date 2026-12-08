package pkmn.decks.deckservice.service;

import org.springframework.data.jpa.repository.JpaRepository;
import pkmn.decks.deckservice.entities.CardSnapshot;

public interface CardSnapshotRepository extends JpaRepository<CardSnapshot, Integer> {
}
