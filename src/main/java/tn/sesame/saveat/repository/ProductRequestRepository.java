package tn.sesame.saveat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.sesame.saveat.entity.ProductRequest;

@Repository
public interface ProductRequestRepository extends JpaRepository<ProductRequest, Long> {
}
