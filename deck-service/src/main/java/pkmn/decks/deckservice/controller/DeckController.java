package pkmn.decks.deckservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pkmn.decks.deckservice.dto.DeckDTO;
import pkmn.decks.deckservice.service.DeckService;

import java.util.List;

@RestController
public class DeckController {

    private Logger logger = LoggerFactory.getLogger(DeckController.class);

    @Autowired
    private DeckService deckService;

    @GetMapping(path = "/decks")
    public List<DeckDTO> getAllDecks() {
        return deckService.getAllDecks();
    }

    @GetMapping(path = "/decks/id/{id}")
    public DeckDTO getDeck(@PathVariable Long id) {
        return deckService.findById(id);
    }

    @PostMapping(path = "/decks")
    public DeckDTO postDeck(@RequestBody DeckDTO deck) {
        return deckService.createDeck(deck);
    }

    @DeleteMapping(path = "/decks/{id}")
    public void deleteDeck(@PathVariable Long id) {
        deckService.deleteDeck(id);
    }



}
