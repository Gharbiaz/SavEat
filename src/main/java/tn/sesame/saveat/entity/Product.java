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
public class Product implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String name;


    private String category;

    @Temporal(TemporalType.DATE)
    private Date expirationDate;

    private Double originalPrice;

    private Double discountedPrice;

    private int quantity;


    @ManyToOne
    private Store store;

    @OneToMany(mappedBy = "product")
    private List<ProductRequest> productRequests = new ArrayList<>();


    @OneToMany(mappedBy = "product")
    private List<Rating> ratings = new ArrayList<>();
}
