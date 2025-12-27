package tn.sesame.saveat.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.sesame.saveat.DTO.RatingDTOs;
import tn.sesame.saveat.entity.Rating;
import tn.sesame.saveat.entity.User;
import tn.sesame.saveat.entity.Store;
import tn.sesame.saveat.entity.Product;
import tn.sesame.saveat.entity.GoodDeal;
import tn.sesame.saveat.repository.RatingRepository;
import tn.sesame.saveat.repository.UserRepository;
import tn.sesame.saveat.repository.StoreRepository;
import tn.sesame.saveat.repository.ProductRepository;
import tn.sesame.saveat.repository.GoodDealRepository;
import tn.sesame.saveat.exceptions.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements IRatingService {
    private final RatingRepository repository;
    private final UserRepository userRepository;
    private final StoreRepository storeRepository;
    private final ProductRepository productRepository;
    private final GoodDealRepository goodDealRepository;

    @Override
    public RatingDTOs createRating(RatingDTOs dto) {
        Rating r = new Rating();
        r.setScore(dto.getScore());
        r.setComment(dto.getComment());
        r.setTimestamp(dto.getTimestamp());
        if (dto.getUserId() != null) r.setUser(userRepository.findById(dto.getUserId()).orElseThrow(() -> new ResourceNotFoundException("User not found")));
        if (dto.getStoreId() != null) r.setStore(storeRepository.findById(dto.getStoreId()).orElseThrow(() -> new ResourceNotFoundException("Store not found")));
        if (dto.getProductId() != null) r.setProduct(productRepository.findById(dto.getProductId()).orElseThrow(() -> new ResourceNotFoundException("Product not found")));
        if (dto.getGoodDealId() != null) r.setGoodDeal(goodDealRepository.findById(dto.getGoodDealId()).orElseThrow(() -> new ResourceNotFoundException("GoodDeal not found")));
        Rating saved = repository.save(r);
        return toDto(saved);
    }

    @Override
    public RatingDTOs getRatingById(Long id) {
        Rating r = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Rating not found"));
        return toDto(r);
    }

    @Override
    public List<RatingDTOs> getAllRatings() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public RatingDTOs updateRating(Long id, RatingDTOs dto) {
        Rating r = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Rating not found"));
        if (dto.getScore() != null) r.setScore(dto.getScore());
        if (dto.getComment() != null) r.setComment(dto.getComment());
        Rating saved = repository.save(r);
        return toDto(saved);
    }

    @Override
    public void deleteRating(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Rating not found");
        repository.deleteById(id);
    }

    private RatingDTOs toDto(Rating r) {
        RatingDTOs dto = new RatingDTOs();
        dto.setRatingId(r.getRatingId());
        dto.setScore(r.getScore());
        dto.setComment(r.getComment());
        dto.setTimestamp(r.getTimestamp());
        dto.setUserId(r.getUser() != null ? r.getUser().getUserId() : null);
        dto.setStoreId(r.getStore() != null ? r.getStore().getStoreId() : null);
        dto.setProductId(r.getProduct() != null ? r.getProduct().getProductId() : null);
        dto.setGoodDealId(r.getGoodDeal() != null ? r.getGoodDeal().getGoodDealId() : null);
        dto.setRatingType(r.getRatingType());
        return dto;
    }
}
