package pkmn.decks.cardservice.service;

import org.springframework.data.jpa.repository.JpaRepository;
import pkmn.decks.cardservice.entities.Attack;

public interface AttackRepository extends JpaRepository<Attack, Integer> {
}
