package tn.sesame.saveat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.sesame.saveat.entity.Store;

@Repository
public interface StoreRepository extends JpaRepository<Store, Long> {
}
