package pkmn.decks.deckmanager.manager;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;
import pkmn.decks.deckmanager.entities.CardSnapshot;
import pkmn.decks.deckmanager.entities.Deck;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class DeckService {

    private final DeckRepository deckRepository;
    private final CardSnapshotRepository cardSnapshotRepository;

    public DeckService(DeckRepository deckRepository, CardSnapshotRepository cardSnapshotRepository) {
        this.deckRepository = deckRepository;
        this.cardSnapshotRepository = cardSnapshotRepository;
    };

    @Transactional
    public Deck createDeck (Deck deck) {

        List<CardSnapshot> persistedCardSnapshotsdeck =
                deck.getCardList().stream().map(cardSnapshotRepository::save).collect(Collectors.toList());
        deck.setCardList(persistedCardSnapshotsdeck);
        deckRepository.save(deck);
        return deck;
    }

    public List<Deck> getAllDecks () {
        return deckRepository.findAll();
    }

    public Deck findById (Integer id) {
        return deckRepository.findById(id).get();
    }

    public void deleteDeck(Integer id){
        deckRepository.deleteById(id);
    }
}
