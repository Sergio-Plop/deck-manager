package pkmn.decks.cardfinder.manager;

import org.springframework.data.jpa.repository.JpaRepository;
import pkmn.decks.cardfinder.entities.Card;

import java.util.List;

public interface CardRepository extends JpaRepository<Card, Integer> {
    List<Card> findByName (String name);
}
