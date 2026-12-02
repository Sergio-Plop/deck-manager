package pkmn.decks.deckmanager.service;

import org.springframework.stereotype.Component;
import pkmn.decks.deckmanager.dto.CardDTO;
import pkmn.decks.deckmanager.entities.CardSnapshot;
import pkmn.decks.deckmanager.rest.CardClient;

@Component
public class CardService {

    private final CardSnapshotRepository cardSnapshotRepository;
    private final CardClient cardClient;

    public CardService(CardSnapshotRepository cardSnapshotRepository, CardClient cardClient) {
        this.cardSnapshotRepository = cardSnapshotRepository;
        this.cardClient = cardClient;
    }

    public CardSnapshot getOrCreateCardSnapshot (Long id){

        
        return cardSnapshotRepository.findById(id.intValue())
                .orElseGet(() -> {
                    CardDTO retrievedCard = cardClient.fetchCard(id);

                    CardSnapshot cardSnapshot = new CardSnapshot(retrievedCard.getId(), retrievedCard.getName());

                    return cardSnapshotRepository.save(cardSnapshot);
                });
    }
}
