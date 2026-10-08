package pkmn.decks.cardfinder.manager;

import org.springframework.data.jpa.repository.JpaRepository;
import pkmn.decks.cardfinder.entities.Attack;

public interface AttackRepository extends JpaRepository<Attack, Integer> {
}
