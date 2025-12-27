package tn.sesame.saveat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.sesame.saveat.entity.GoodDeal;

@Repository
public interface GoodDealRepository extends JpaRepository<GoodDeal, Long> {
}
