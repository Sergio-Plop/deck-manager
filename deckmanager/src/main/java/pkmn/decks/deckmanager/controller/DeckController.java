package pkmn.decks.deckmanager.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pkmn.decks.deckmanager.dto.DeckDTO;
import pkmn.decks.deckmanager.entities.Deck;
import pkmn.decks.deckmanager.manager.DeckService;

import java.util.List;

@RestController
public class DeckController {

    private Logger logger = LoggerFactory.getLogger(DeckController.class);

    @Autowired
    private DeckService deckService;

    @GetMapping(path = "/decks")
    public List<Deck> getAllDecks() {
        return deckService.getAllDecks();
    }

    @GetMapping(path = "/decks/id/{id}")
    public Deck getAllDecks(@PathVariable Integer id) {
        return deckService.findById(id);
    }

    @PostMapping(path = "/decks")
    public DeckDTO postDeck(@RequestBody DeckDTO deck) {
        return deckService.createDeck(deck);
    }

    @DeleteMapping(path = "/decks/{id}")
    public void postDeck(@PathVariable Integer id) {
        deckService.deleteDeck(id);
    }



}
