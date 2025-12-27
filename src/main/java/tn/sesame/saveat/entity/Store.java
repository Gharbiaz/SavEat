package tn.sesame.saveat.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Store implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long storeId;
    private String name;
    private String location;
    private String category;

@ManyToOne
  private User owner;


    @OneToMany(mappedBy = "store")
    private List<Rating> ratings = new ArrayList<>();

    @OneToMany(mappedBy = "store")
    private List<Product> products = new ArrayList<>();


}
