package pkmn.decks.deckservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pkmn.decks.deckservice.dto.CreateDeckRequest;
import pkmn.decks.deckservice.dto.DeckResponse;
import pkmn.decks.deckservice.dto.UpdateDeckRequest;
import pkmn.decks.deckservice.service.DeckService;

import java.util.List;

@RestController
public class DeckController {

    private Logger logger = LoggerFactory.getLogger(DeckController.class);

    @Autowired
    private DeckService deckService;

    @GetMapping(path = "/decks")
    public List<DeckResponse> getAllDecks() {
        return deckService.getAllDecks();
    }

    @GetMapping(path = "/decks/{id}")
    public DeckResponse getDeck(@PathVariable Long id) {
        return deckService.findById(id);
    }

    @PostMapping(path = "/decks")
    public DeckResponse postDeck(@RequestBody CreateDeckRequest deckRequest) {
        return deckService.createDeck(deckRequest);
    }

    @PutMapping(path = "/decks/{id}")
    public DeckResponse updateDeck(@RequestBody UpdateDeckRequest deckRequest, @PathVariable Long id) {
        return deckService.updateDeck(deckRequest, id);
    }

    @DeleteMapping(path = "/decks/{id}")
    public void deleteDeck(@PathVariable Long id) {
        deckService.deleteDeck(id);
    }
}