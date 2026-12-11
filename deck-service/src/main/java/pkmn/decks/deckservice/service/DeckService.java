package pkmn.decks.deckservice.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;
import pkmn.decks.deckservice.dto.CreateDeckRequest;
import pkmn.decks.deckservice.dto.DeckResponse;
import pkmn.decks.deckservice.dto.UpdateDeckRequest;
import pkmn.decks.deckservice.entities.CardSnapshot;
import pkmn.decks.deckservice.entities.Deck;
import pkmn.decks.deckservice.entities.DeckSlot;
import pkmn.decks.deckservice.exception.DeckNotFoundException;
import pkmn.decks.deckservice.exception.MaxCopiesExceededException;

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
    public DeckResponse createDeck (CreateDeckRequest deckRequest) {

        Deck newDeck = new Deck();

        fillDeckSlots(newDeck, deckRequest.cardIds());

        newDeck.setName(deckRequest.name());

        deckRepository.save(newDeck);

        return DeckResponse.convertDeck(newDeck);
    }

    @Transactional
    public DeckResponse updateDeck (UpdateDeckRequest deckRequest, Long deckId) {

        Deck deck = deckRepository.findById(deckId).orElseThrow(() -> new DeckNotFoundException(deckId));

        deck.getSlots().clear();
        deckRepository.flush();
        fillDeckSlots(deck, deckRequest.cardIds());
        deck.setName(deckRequest.name());

        deckRepository.save(deck);

        return DeckResponse.convertDeck(deck);
    }

    public List<DeckResponse> getAllDecks () {
        return deckRepository.findAll().stream().map(DeckResponse::convertDeck).collect(Collectors.toList());
    }

    public DeckResponse findById (Long id) {

        return DeckResponse.convertDeck(deckRepository.findById(id).orElseThrow(() -> new DeckNotFoundException(id)));
    }

    public void deleteDeck(Long id){
        deckRepository.deleteById(id);
    }

    private void fillDeckSlots (Deck deck, List<Long> cardIds) {
        Map<Long, Integer> cardsWithQuantities = cardIds.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.summingInt(id -> 1)
                ));

        cardsWithQuantities.forEach((id, quantity) -> {
            if (quantity > DeckSlot.MAX_COPIES_PER_DECK) {
                throw new MaxCopiesExceededException(deck.getId(), id, quantity);
            }

            CardSnapshot card = cardService.getOrCreateCardSnapshot(id);

            DeckSlot slot = new DeckSlot(deck, card, quantity);

            deck.getSlots().add(slot);
        });
    }
}
