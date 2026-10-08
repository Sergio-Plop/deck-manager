package pkmn.decks.cardfinder.manager;

import org.springframework.stereotype.Component;
import pkmn.decks.cardfinder.constants.CardRelations;
import pkmn.decks.cardfinder.constants.RelationTypes;
import pkmn.decks.cardfinder.entities.Card;
import pkmn.decks.cardfinder.entities.Relation;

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

        if (!Objects.isNull(card.getRelatedCards()) && !card.getRelatedCards().isEmpty()){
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

        HashMap<Integer, CardRelations> cardRelations = card.getRelatedCards();

        Set<Relation> relatedTo = new HashSet<>();
        Set<Relation> relatesFrom = new HashSet<>();

        cardRelations.forEach((relatedId, relationType) -> {

            Card relatedCard = cardRepository.findById(relatedId).get();

            switch (relationType) {
                case EVOLVES_FROM:
                    relatesFrom.add(new Relation(relatedCard, card, RelationTypes.EVOLVES_TO));
                    break;

                case EVOLVES_TO:
                    relatedTo.add(new Relation(card, relatedCard, RelationTypes.EVOLVES_TO));
                    break;

                case AFFECTS:
                    relatedTo.add(new Relation(card, relatedCard, RelationTypes.AFFECTS));
                    break;
            }
        });

        card.setRelatesFrom(relatesFrom);
        card.setRelatedTo(relatedTo);
    }

    private void recoverRelations(Card card){

        HashMap<Integer, CardRelations> cardRelations = new HashMap<>();

        Set<Relation> relatedTo = card.getRelatedTo();
        Set<Relation> relatesFrom = card.getRelatesFrom();

        relatedTo.forEach((relation -> {
            if(relation.getRelationType().equals(RelationTypes.AFFECTS)){
                cardRelations.put(relation.getRelatedTo().getId(), CardRelations.AFFECTS);
            } else if (relation.getRelationType().equals(RelationTypes.EVOLVES_TO)) {
                cardRelations.put(relation.getRelatedTo().getId(), CardRelations.EVOLVES_TO);
            }
        }));

        relatesFrom.forEach((relation -> {
            if(relation.getRelationType().equals(RelationTypes.AFFECTS)){
                cardRelations.put(relation.getRelates().getId(), CardRelations.AFFECTS);
            } else if (relation.getRelationType().equals(RelationTypes.EVOLVES_TO)) {
                cardRelations.put(relation.getRelates().getId(), CardRelations.EVOLVES_FROM);
            }
        }));

        card.setRelatedCards(cardRelations);
    }
}
