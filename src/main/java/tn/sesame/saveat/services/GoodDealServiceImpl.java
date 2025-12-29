package tn.sesame.saveat.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.sesame.saveat.DTO.GoodDealDTOs;
import tn.sesame.saveat.entity.GoodDeal;
import tn.sesame.saveat.entity.User;
import tn.sesame.saveat.repository.GoodDealRepository;
import tn.sesame.saveat.repository.UserRepository;
import tn.sesame.saveat.exceptions.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GoodDealServiceImpl implements IGoodDealService {
    private final GoodDealRepository repository;
    private final UserRepository userRepository;

    @Override
    public GoodDealDTOs createGoodDeal(GoodDealDTOs dto) {
        GoodDeal g = new GoodDeal();
        g.setTitle(dto.getTitle());
        g.setDescription(dto.getDescription());
        g.setImageUrl(dto.getImageUrl());
        g.setCreatedAt(dto.getCreatedAt());
        g.setLocation(dto.getLocation());
        g.setLatitude(dto.getLatitude());
        g.setLongitude(dto.getLongitude());
        if (dto.getUserId() != null) {
            User u = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found"));
            g.setUser(u);
        }
        GoodDeal saved = repository.save(g);
        return toDto(saved);
    }

    @Override
    public GoodDealDTOs getGoodDealById(Long id) {
        GoodDeal g = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("GoodDeal not found"));
        return toDto(g);
    }

    @Override
    public List<GoodDealDTOs> getAllGoodDeals() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public GoodDealDTOs updateGoodDeal(Long id, GoodDealDTOs dto) {
        GoodDeal g = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("GoodDeal not found"));
        if (dto.getTitle() != null)
            g.setTitle(dto.getTitle());
        if (dto.getDescription() != null)
            g.setDescription(dto.getDescription());
        if (dto.getImageUrl() != null)
            g.setImageUrl(dto.getImageUrl());
        if (dto.getLocation() != null)
            g.setLocation(dto.getLocation());
        if (dto.getLatitude() != null)
            g.setLatitude(dto.getLatitude());
        if (dto.getLongitude() != null)
            g.setLongitude(dto.getLongitude());
        if (dto.getUserId() != null) {
            User u = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found"));
            g.setUser(u);
        }
        GoodDeal saved = repository.save(g);
        return toDto(saved);
    }

    @Override
    public void deleteGoodDeal(Long id) {
        if (!repository.existsById(id))
            throw new ResourceNotFoundException("GoodDeal not found");
        repository.deleteById(id);
    }

    private GoodDealDTOs toDto(GoodDeal g) {
        GoodDealDTOs dto = new GoodDealDTOs();
        dto.setGoodDealId(g.getGoodDealId());
        dto.setTitle(g.getTitle());
        dto.setDescription(g.getDescription());
        dto.setImageUrl(g.getImageUrl());
        dto.setCreatedAt(g.getCreatedAt());
        dto.setLocation(g.getLocation());
        dto.setLatitude(g.getLatitude());
        dto.setLongitude(g.getLongitude());
        dto.setUserId(g.getUser() != null ? g.getUser().getUserId() : null);
        return dto;
    }

    @Override
    public List<GoodDealDTOs> findNearby(Double lat, Double lon, Double radiusKm) {
        return repository.findNearbyDeals(lat, lon, radiusKm).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
