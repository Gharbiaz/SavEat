package tn.sesame.saveat.services;

import tn.sesame.saveat.DTO.GoodDealDTOs;
import java.util.List;

public interface IGoodDealService {
    GoodDealDTOs createGoodDeal(GoodDealDTOs dto);

    GoodDealDTOs getGoodDealById(Long id);

    List<GoodDealDTOs> getAllGoodDeals();

    GoodDealDTOs updateGoodDeal(Long id, GoodDealDTOs dto);

    void deleteGoodDeal(Long id);

    List<GoodDealDTOs> findNearby(Double lat, Double lon, Double radiusKm);
}
