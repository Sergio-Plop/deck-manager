package pkmn.decks.cardservice.service;

import org.springframework.data.jpa.repository.JpaRepository;
import pkmn.decks.cardservice.entities.Card;

import java.util.List;

public interface CardRepository extends JpaRepository<Card, Long> {
    List<Card> findByName (String name);
}
