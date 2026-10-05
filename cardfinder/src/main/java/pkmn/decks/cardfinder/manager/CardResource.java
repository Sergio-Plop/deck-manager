package pkmn.decks.cardfinder.manager;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import pkmn.decks.cardfinder.entities.Card;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Component
public class CardResource {

    private CardRepository cardRepository;

    public CardResource(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public List<Card> getAllCards() {
        return cardRepository.findAll();
    }

    public Card createCard(Card card){
        return cardRepository.save(card);
    }

    public Card findById (Long id){
        Optional<Card> probableCard = cardRepository.findById(id);

        return probableCard.orElse(null);
    }

    public List<Card> findByName (String name){
        return cardRepository.findByName(name);
    }

    public void deleteCard (Long id){
        cardRepository.deleteById(id);
    }


}
