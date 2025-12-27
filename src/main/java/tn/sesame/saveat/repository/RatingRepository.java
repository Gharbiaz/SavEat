package tn.sesame.saveat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.sesame.saveat.entity.Rating;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
}
