package pkmn.decks.deckservice.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;
import pkmn.decks.deckservice.dto.DeckDTO;
import pkmn.decks.deckservice.entities.CardSnapshot;
import pkmn.decks.deckservice.entities.Deck;
import pkmn.decks.deckservice.entities.DeckSlot;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class DeckService {

    private final DeckRepository deckRepository;
    private final CardService cardService;

    public DeckService(DeckRepository deckRepository, CardService cardService) {
        this.deckRepository = deckRepository;
        this.cardService = cardService;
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

            CardSnapshot card = cardService.getOrCreateCardSnapshot(id);

            DeckSlot slot = new DeckSlot(newDeck, card, quantity);

            newDeck.getSlots().add(slot);
        });

        newDeck.setName(deck.getName());

        deckRepository.save(newDeck);

        return DeckDTO.convertDeck(newDeck);
    }

    public List<DeckDTO> getAllDecks () {
        return deckRepository.findAll().stream().map(DeckDTO::convertDeck).collect(Collectors.toList());
    }

    public DeckDTO findById (Long id) {
        return DeckDTO.convertDeck(deckRepository.findById(id).get());
    }

    public void deleteDeck(Long id){
        deckRepository.deleteById(id);
    }
}
