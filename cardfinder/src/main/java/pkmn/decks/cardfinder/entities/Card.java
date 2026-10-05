package pkmn.decks.cardfinder.entities;

import com.fasterxml.jackson.annotation.JsonCreator;
import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Card {

    @Id
    @GeneratedValue
    private Long id;
    private String cardName;
    private String cardType;
    private String elementType;
    private String ability;
    private int HP;

    @OneToMany(mappedBy = "card")
    private Set<Attack> attacks;

    @OneToMany(mappedBy = "relates")
    private Set<Relation> relates;

    @OneToMany(mappedBy = "relatedTo")
    private Set<Relation> relatedTo;

    private Set<String> keywords;

    @JsonCreator
    public Card() {
    }

    public Card(Long id, String cardType, String cardName, String elementType, String ability,
                int HP, Set<String> keywords, Set<Relation> relatedTo, Set<Relation> relates, Set<Attack> attacks) {
        this.id = id;
        this.cardType = cardType;
        this.cardName = cardName;
        this.elementType = elementType;
        this.ability = ability;
        this.HP = HP;
        this.attacks = attacks;
        this.keywords = keywords;
        this.relates = relates;
        this.relatedTo = relatedTo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCardName() {
        return cardName;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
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

    public Set<Relation> getRelates() {
        return relates;
    }

    public void setRelates(Set<Relation> relates) {
        this.relates = relates;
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
}
