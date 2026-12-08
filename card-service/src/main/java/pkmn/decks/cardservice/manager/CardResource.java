package pkmn.decks.cardservice.manager;

import org.springframework.stereotype.Component;
import pkmn.decks.cardservice.entities.Card;

import java.util.*;

@Component
public class CardResource {

    private CardRepository cardRepository;

    public CardResource(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public List<Card> getAllCards() {

        List<Card> cards = cardRepository.findAll();

        cards.forEach((this::recoverRelations));

        return cards;
    }

    public Card createCard(Card card){

        if (!Objects.isNull(card.getRelatedCardIds()) && !card.getRelatedCardIds().isEmpty()){
            persistRelations(card);
        }
        return cardRepository.save(card);
    }

    public Card findById (Integer id){
        Optional<Card> probableCard = cardRepository.findById(id);

        return probableCard.orElse(null);
    }

    public List<Card> findByName (String name){
        return cardRepository.findByName(name);
    }

    public void deleteCard (Integer id){
        cardRepository.deleteById(id);
    }

    private void persistRelations(Card card){

        Set<Integer> cardIds = card.getRelatedCardIds();
        cardRepository.save(card);

        cardIds.forEach((relatedCardId) -> {
            Card relatedCard = cardRepository.findById(relatedCardId).get();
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
