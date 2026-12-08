package pkmn.decks.cardservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pkmn.decks.cardservice.entities.Card;
import pkmn.decks.cardservice.manager.CardResource;

import java.util.List;

@RestController
public class CardController {

    private Logger logger = LoggerFactory.getLogger(CardController.class);

    @Autowired
    private CardResource cardResource;

    @GetMapping(path = "/cards")
    public List<Card> getAllCards() {
        return cardResource.getAllCards();
    }

    @GetMapping(path = "/cards/name/{name}")
    public List<Card> getAllCards(@PathVariable String name) {
        return cardResource.findByName(name);
    }

    @GetMapping(path = "/cards/id/{id}")
    public Card getAllCards(@PathVariable Integer id) {
        return cardResource.findById(id);
    }

    @PostMapping(path = "/cards")
    public Card postCard(@RequestBody Card card) {
        return cardResource.createCard(card);
    }

    @DeleteMapping(path = "/cards/{id}")
    public void postCard(@PathVariable Integer id) {
        cardResource.deleteCard(id);
    }



}
