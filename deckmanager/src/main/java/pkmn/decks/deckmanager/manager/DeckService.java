package pkmn.decks.deckmanager.manager;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;
import pkmn.decks.deckmanager.dto.DeckDTO;
import pkmn.decks.deckmanager.entities.CardSnapshot;
import pkmn.decks.deckmanager.entities.Deck;
import pkmn.decks.deckmanager.entities.DeckSlot;

import java.util.*;
import java.util.function.Function;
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
    public DeckDTO createDeck (DeckDTO deck) {

        Deck newDeck = new Deck();
        List<Long> cardIds = deck.getCardIds();

        Map<Long, Integer> cardsWithQuantities = cardIds.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.summingInt(id -> 1)
                ));

        cardsWithQuantities.forEach((id, quantity) -> {
            if (quantity > DeckSlot.MAX_COPIES_PER_DECK) {
                throw new IllegalArgumentException(
                        "Card " + id + " included " + quantity + " times.");
            }


            //TODO: crear método de búsqueda de snapshots
            CardSnapshot card = cardSnapshotRepository.findById(id.intValue()).get();

            DeckSlot slot = new DeckSlot(newDeck, card, quantity);

            newDeck.getSlots().add(slot);
        });

        newDeck.setName(deck.getName());

        deckRepository.save(newDeck);

        return DeckDTO.convertDeck(newDeck);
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
