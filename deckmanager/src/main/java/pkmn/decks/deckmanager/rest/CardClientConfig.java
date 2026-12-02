package pkmn.decks.deckmanager.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class CardClientConfig {
    @Bean
    public RestClient cardRestClient(RestClient.Builder builder,
                                     @Value("${card.service.base-url}") String baseUrl) {
        return builder
                .baseUrl(baseUrl)
                .build();
    }
}
