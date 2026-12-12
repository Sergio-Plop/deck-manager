package pkmn.decks.cardservice.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import pkmn.decks.cardservice.constants.EnergyType;

import java.util.List;

@Entity
public class Attack {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull
    private String name;
    private String effect;
    private Integer damage;

    @NotNull
    @ManyToOne
    private Card card;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "text[]")
    private List<EnergyType> cost;

    public Attack() {
    }

    public Attack(Long id, String name, int damage, List<EnergyType> cost, Card card, String effect) {
        this.id = id;
        this.name = name;
        this.damage = damage;
        this.cost = cost;
        this.card = card;
        this.effect = effect;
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

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public List<EnergyType> getCost() {
        return cost;
    }

    public void setCost(List<EnergyType> cost) {
        this.cost = cost;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public String getEffect() {
        return effect;
    }

    public void setEffect(String effect) {
        this.effect = effect;
    }
}
