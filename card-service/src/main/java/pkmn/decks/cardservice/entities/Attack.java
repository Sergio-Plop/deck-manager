package pkmn.decks.cardservice.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Attack {

    @Id
    @GeneratedValue
    private Integer id;
    private String name;
    private String effect;
    private int damage;

    @ManyToOne
    private Card card;

    private List<String> cost;

    public Attack() {
    }

    public Attack(Integer id, String name, int damage, List<String> cost, Card card, String effect) {
        this.id = id;
        this.name = name;
        this.damage = damage;
        this.cost = cost;
        this.card = card;
        this.effect = effect;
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

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public List<String> getCost() {
        return cost;
    }

    public void setCost(List<String> cost) {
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
