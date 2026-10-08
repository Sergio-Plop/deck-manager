package pkmn.decks.cardfinder.entities;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.HashSet;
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
    private Set<Integer> relatedCardIds;

    @OneToMany(mappedBy = "card", fetch = FetchType.EAGER)
    private Set<Attack> attacks;

    @ManyToMany
    @JsonIgnore
    @JoinTable(
            name = "card_relationship",
            joinColumns = @JoinColumn(name = "card_id"),
            inverseJoinColumns = @JoinColumn(name = "related_card_id")
    )
    private Set<Card> relatedCards = new HashSet<>();

    private Set<String> keywords;

    @JsonCreator
    public Card() {
    }

    public Card(Integer id, String cardType, String name, String elementType, String ability,
                int HP, Set<String> keywords,Set<Attack> attacks, Set<Card> relatedCards, Set<Integer> relatedCardIds) {
        this.id = id;
        this.cardType = cardType;
        this.name = name;
        this.elementType = elementType;
        this.ability = ability;
        this.HP = HP;
        this.attacks = attacks;
        this.keywords = keywords;
        this.relatedCards = relatedCards;
        this.relatedCardIds = relatedCardIds;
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

    public Set<Attack> getAttacks() {
        return attacks;
    }

    public void setAttacks(Set<Attack> attacks) {
        this.attacks = attacks;
    }

    public Set<Card> getRelatedCards() {
        return relatedCards;
    }

    public void setRelatedCards(Set<Card> relatedCards) {
        this.relatedCards = relatedCards;
    }

    public Set<Integer> getRelatedCardIds() {
        return relatedCardIds;
    }

    public void setRelatedCardIds(Set<Integer> relatedCardIds) {
        this.relatedCardIds = relatedCardIds;
    }
}
