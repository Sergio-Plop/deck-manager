package pkmn.decks.cardfinder.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import pkmn.decks.cardfinder.constants.RelationTypes;

@Entity
public class Relation {

    @Id
    @GeneratedValue
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JsonIgnore
    private Card relates;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JsonIgnore
    private Card relatedTo;

    @Enumerated(EnumType.STRING)
    private RelationTypes relationType;

    public Relation() {
    }

    public Relation(Integer id, Card relates, Card relatedTo, RelationTypes relationType) {
        this.id = id;
        this.relates = relates;
        this.relatedTo = relatedTo;
        this.relationType = relationType;
    }

    public Relation(Card relates, Card relatedTo, RelationTypes relationType) {
        this.relates = relates;
        this.relatedTo = relatedTo;
        this.relationType = relationType;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Card getRelates() {
        return relates;
    }

    public void setRelates(Card relates) {
        this.relates = relates;
    }

    public Card getRelatedTo() {
        return relatedTo;
    }

    public void setRelatedTo(Card relatedTo) {
        this.relatedTo = relatedTo;
    }

    public RelationTypes getRelationType() {
        return relationType;
    }

    public void setRelationType(RelationTypes relationType) {
        this.relationType = relationType;
    }
}
