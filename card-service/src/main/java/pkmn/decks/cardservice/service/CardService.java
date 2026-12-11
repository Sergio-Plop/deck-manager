package pkmn.decks.cardservice.service;

import org.springframework.stereotype.Component;
import pkmn.decks.cardservice.dto.CardRequest;
import pkmn.decks.cardservice.dto.CardResponse;
import pkmn.decks.cardservice.entities.Card;
import pkmn.decks.cardservice.exception.CardNotFoundException;

import java.util.*;

@Component
public class CardService {

    private CardRepository cardRepository;

    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public List<CardResponse> getAllCards() {

        List<Card> cards = cardRepository.findAll();

        cards.forEach(this::recoverRelations);

        return cards.stream().map(CardResponse::convertCard).toList();
    }

    public CardResponse createCard(CardRequest card){

        Card createdCard = card.toCard();

        if (!Objects.isNull(createdCard.getRelatedCardIds()) && !createdCard.getRelatedCardIds().isEmpty()){
            persistRelations(createdCard);
        }

        cardRepository.save(createdCard);

        return CardResponse.convertCard(createdCard);
    }

    public CardResponse findById (Long id){
        Card card = cardRepository.findById(id)
                .orElseThrow(() -> new CardNotFoundException(id));

        return CardResponse.convertCard(card);
    }

    public List<CardResponse> findByName (String name){
        return cardRepository.findByName(name).stream().map(CardResponse::convertCard).toList();
    }

    public void deleteCard (Long id){
        cardRepository.deleteById(id);
    }

    private void persistRelations(Card card){

        Set<Long> cardIds = card.getRelatedCardIds();
        cardRepository.save(card);

        cardIds.forEach((relatedCardId) -> {
            Card relatedCard = cardRepository.findById(relatedCardId)
                    .orElseThrow(() -> new CardNotFoundException(relatedCardId));
            relatedCard.getRelatedCards().add(card);
            card.getRelatedCards().add(relatedCard);
            cardRepository.save(relatedCard);
        });
    }

    private void recoverRelations(Card card){

        Set<Card> cardRelations = card.getRelatedCards();
        card.setRelatedCardIds(new HashSet<>());

        cardRelations.forEach((relatedCard -> card.getRelatedCardIds().add(relatedCard.getId())));
    }
}
