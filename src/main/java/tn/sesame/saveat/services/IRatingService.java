package tn.sesame.saveat.services;

import java.util.List;
import tn.sesame.saveat.DTO.RatingDTOs;

public interface IRatingService {
    RatingDTOs createRating(RatingDTOs dto);
    RatingDTOs getRatingById(Long id);
    List<RatingDTOs> getAllRatings();
    RatingDTOs updateRating(Long id, RatingDTOs dto);
    void deleteRating(Long id);
}
