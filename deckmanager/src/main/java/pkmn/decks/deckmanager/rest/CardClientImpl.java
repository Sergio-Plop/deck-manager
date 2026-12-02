package pkmn.decks.deckmanager.rest;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import pkmn.decks.deckmanager.dto.CardDTO;

@Service
public class CardClientImpl implements CardClient {

    private final RestClient cardRestClient;

    public CardClientImpl(RestClient cardRestClient) {
        this.cardRestClient = cardRestClient;
    }

    @Override
    public CardDTO fetchCard(Long id) {
        return cardRestClient.get()
                .uri("/cards/id/{id}", id)
                .retrieve()
                .body(CardDTO.class);
    }
}
