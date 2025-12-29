package tn.sesame.saveat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.sesame.saveat.entity.GoodDeal;
import java.util.List;

@Repository
public interface GoodDealRepository extends JpaRepository<GoodDeal, Long> {

    @Query("SELECT g FROM GoodDeal g WHERE " +
            "(6371 * acos(cos(radians(:lat)) * cos(radians(g.latitude)) * " +
            "cos(radians(g.longitude) - radians(:lon)) + " +
            "sin(radians(:lat)) * sin(radians(g.latitude)))) < :distance")
    List<GoodDeal> findNearbyDeals(@Param("lat") Double lat,
            @Param("lon") Double lon,
            @Param("distance") Double distance);
}
