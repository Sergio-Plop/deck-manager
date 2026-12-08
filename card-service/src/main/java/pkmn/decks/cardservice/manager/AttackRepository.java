package pkmn.decks.cardservice.manager;

import org.springframework.data.jpa.repository.JpaRepository;
import pkmn.decks.cardservice.entities.Attack;

public interface AttackRepository extends JpaRepository<Attack, Integer> {
}
