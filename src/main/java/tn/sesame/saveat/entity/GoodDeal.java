package tn.sesame.saveat.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GoodDeal implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long goodDealId;


    private String title;


    private String description;

    private String imageUrl;

    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;

    private String location;

    private Double latitude;

    private Double longitude;

    @ManyToOne
    private User user;


    @OneToMany(mappedBy = "goodDeal")
    private List<Comment> comments = new ArrayList<>();


    @OneToMany(mappedBy = "goodDeal")
    private List<Rating> ratings = new ArrayList<>();
}
