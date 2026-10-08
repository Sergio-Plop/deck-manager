package pkmn.decks.cardfinder.entities;

import com.fasterxml.jackson.annotation.JsonCreator;
import jakarta.persistence.*;
import pkmn.decks.cardfinder.constants.CardRelations;

import java.util.HashMap;
import java.util.Set;

@Entity
public class Card {

    @Id
    @GeneratedValue
    private Integer id;
    private String name;
    private String cardType;
    private String elementType;
    private String ability;
    private int HP;

    @Transient
    private HashMap<Integer, CardRelations> relatedCards;

    @OneToMany(mappedBy = "card", fetch = FetchType.EAGER)
    private Set<Attack> attacks;


    @OneToMany(mappedBy = "relates", cascade = CascadeType.ALL)
    private Set<Relation> relatesFrom;

    @OneToMany(mappedBy = "relatedTo", cascade = CascadeType.ALL)
    private Set<Relation> relatedTo;

    private Set<String> keywords;

    @JsonCreator
    public Card() {
    }

    public Card(Integer id, String cardType, String name, String elementType, String ability,
                int HP, Set<String> keywords, Set<Relation> relatedTo, Set<Relation> relatesFrom, Set<Attack> attacks,
                HashMap<Integer, CardRelations> relatedCards) {
        this.id = id;
        this.cardType = cardType;
        this.name = name;
        this.elementType = elementType;
        this.ability = ability;
        this.HP = HP;
        this.attacks = attacks;
        this.keywords = keywords;
        this.relatesFrom = relatesFrom;
        this.relatedTo = relatedTo;
        this.relatedCards = relatedCards;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public String getElementType() {
        return elementType;
    }

    public void setElementType(String elementType) {
        this.elementType = elementType;
    }

    public String getAbility() {
        return ability;
    }

    public void setAbility(String ability) {
        this.ability = ability;
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public Set<String> getKeywords() {
        return keywords;
    }

    public void setKeywords(Set<String> keywords) {
        this.keywords = keywords;
    }

    public Set<Relation> getRelatesFrom() {
        return relatesFrom;
    }

    public void setRelatesFrom(Set<Relation> relatesFrom) {
        this.relatesFrom = relatesFrom;
    }

    public Set<Relation> getRelatedTo() {
        return relatedTo;
    }

    public void setRelatedTo(Set<Relation> relatedTo) {
        this.relatedTo = relatedTo;
    }

    public Set<Attack> getAttacks() {
        return attacks;
    }

    public void setAttacks(Set<Attack> attacks) {
        this.attacks = attacks;
    }

    public HashMap<Integer, CardRelations> getRelatedCards() {
        return relatedCards;
    }

    public void setRelatedCards(HashMap<Integer, CardRelations> relatedCards) {
        this.relatedCards = relatedCards;
    }
}
