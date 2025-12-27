package tn.sesame.saveat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.sesame.saveat.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
