package pkmn.decks.cardservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pkmn.decks.cardservice.dto.CardRequest;
import pkmn.decks.cardservice.dto.CardResponse;
import pkmn.decks.cardservice.service.CardService;

import java.util.List;

@RestController
public class CardController {

    private Logger logger = LoggerFactory.getLogger(CardController.class);

    @Autowired
    private CardService cardService;

    @GetMapping(path = "/cards")
    public List<CardResponse> getAllCards() {
        return cardService.getAllCards();
    }

    @GetMapping(path = "/cards/name/{name}")
    public List<CardResponse> getAllCards(@PathVariable String name) {
        return cardService.findByName(name);
    }

    @GetMapping(path = "/cards/{id}")
    public CardResponse getAllCards(@PathVariable Long id) {
        return cardService.findById(id);
    }

    @PostMapping(path = "/cards")
    public CardResponse postCard(@RequestBody CardRequest card) {
        return cardService.createCard(card);
    }

    @DeleteMapping(path = "/cards/{id}")
    public void postCard(@PathVariable Long id) {
        cardService.deleteCard(id);
    }



}
