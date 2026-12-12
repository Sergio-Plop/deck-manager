package pkmn.decks.cardservice.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull
    private String name;
    @NotNull
    private String cardType;
    private String elementType;
    private String ability;
    private Integer hp;

    @Transient
    private Set<Long> relatedCardIds;

    @OneToMany(mappedBy = "card")
    private Set<Attack> attacks;

    @ManyToMany
    @JsonIgnore
    @JoinTable(
            name = "card_relationship",
            joinColumns = @JoinColumn(name = "card_id"),
            inverseJoinColumns = @JoinColumn(name = "related_card_id")
    )
    private Set<Card> relatedCards = new HashSet<>();

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(columnDefinition = "text[]")
    private Set<String> keywords;

    public Card() {
    }

    public Card(String cardType, String name, String elementType, String ability,
                int hp, Set<String> keywords, Set<Attack> attacks, Set<Card> relatedCards, Set<Long> relatedCardIds) {
        this.cardType = cardType;
        this.name = name;
        this.elementType = elementType;
        this.ability = ability;
        this.hp = hp;
        this.attacks = attacks;
        this.keywords = keywords;
        this.relatedCards = relatedCards;
        this.relatedCardIds = relatedCardIds;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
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

    public Set<Long> getRelatedCardIds() {
        return relatedCardIds;
    }

    public void setRelatedCardIds(Set<Long> relatedCardIds) {
        this.relatedCardIds = relatedCardIds;
    }
}
