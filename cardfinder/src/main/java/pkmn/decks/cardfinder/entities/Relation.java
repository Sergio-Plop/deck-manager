package pkmn.decks.cardfinder.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Relation {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Card relates;

    @ManyToOne
    private Card relatedTo;

    private String relationType;

    public Relation() {
    }

    public Relation(Long id, Card relates, Card relatedTo, String relationType) {
        this.id = id;
        this.relates = relates;
        this.relatedTo = relatedTo;
        this.relationType = relationType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public String getRelationType() {
        return relationType;
    }

    public void setRelationType(String relationType) {
        this.relationType = relationType;
    }
}
