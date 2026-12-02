package pkmn.decks.deckmanager.service;

import org.springframework.data.jpa.repository.JpaRepository;
import pkmn.decks.deckmanager.entities.CardSnapshot;

public interface CardSnapshotRepository extends JpaRepository<CardSnapshot, Integer> {
}
