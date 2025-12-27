package tn.sesame.saveat.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Rating implements Serializable {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long ratingId;

    private int score; // 1 to 5

    private String comment;

    @Temporal(TemporalType.TIMESTAMP)
    private Date timestamp;

    @ManyToOne
    private User user;

    @ManyToOne
    private Store store;

    @ManyToOne
    private Product product;

    @ManyToOne
    private GoodDeal goodDeal;


    @Enumerated(EnumType.STRING)
    private RatingType ratingType;

    // Méthode utilitaire pour vérifier la cohérence des relations
    public boolean isValidRating() {
        int count = 0;
        if (store != null) count++;
        if (product != null) count++;
        if (goodDeal != null) count++;

        return count == 1; // Un rating doit être associé à exactement une entité
    }

    @PrePersist
    @PreUpdate
    private void validateRating() {
        if (!isValidRating()) {
            throw new IllegalStateException("A rating must be associated with exactly one entity (Store, Product or GoodDeal)");
        }

        if (ratingType == null) {
            if (store != null) {
                ratingType = RatingType.STORE;
            } else if (product != null) {
                ratingType = RatingType.PRODUCT;
            } else if (goodDeal != null) {
                ratingType = RatingType.GOOD_DEAL;
            }}}



}
