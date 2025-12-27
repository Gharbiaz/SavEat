package tn.sesame.saveat.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.sesame.saveat.DTO.StoreDTOs;
import tn.sesame.saveat.entity.Store;
import tn.sesame.saveat.entity.User;
import tn.sesame.saveat.repository.StoreRepository;
import tn.sesame.saveat.repository.UserRepository;
import tn.sesame.saveat.exceptions.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StoreServiceImpl implements IStoreService {
    private final StoreRepository storeRepository;
    private final UserRepository userRepository;

    @Override
    public StoreDTOs createStore(StoreDTOs dto) {
        Store s = new Store();
        s.setName(dto.getName());
        s.setLocation(dto.getLocation());
        s.setCategory(dto.getCategory());
        if (dto.getOwnerId() != null) {
            User owner = userRepository.findById(dto.getOwnerId())
                .orElseThrow(() -> new ResourceNotFoundException("User (owner) not found"));
            s.setOwner(owner);
        }
        Store saved = storeRepository.save(s);
        return toDto(saved);
    }

    @Override
    public StoreDTOs getStoreById(Long id) {
        Store s = storeRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Store not found"));
        return toDto(s);
    }

    @Override
    public List<StoreDTOs> getAllStores() {
        return storeRepository.findAll().stream()
            .map(this::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public StoreDTOs updateStore(Long id, StoreDTOs dto) {
        Store s = storeRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Store not found"));
        if (dto.getName() != null) s.setName(dto.getName());
        if (dto.getLocation() != null) s.setLocation(dto.getLocation());
        if (dto.getCategory() != null) s.setCategory(dto.getCategory());
        if (dto.getOwnerId() != null) {
            User owner = userRepository.findById(dto.getOwnerId())
                .orElseThrow(() -> new ResourceNotFoundException("User (owner) not found"));
            s.setOwner(owner);
        }
        Store saved = storeRepository.save(s);
        return toDto(saved);
    }

    @Override
    public void deleteStore(Long id) {
        if (!storeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Store not found");
        }
        storeRepository.deleteById(id);
    }

    private StoreDTOs toDto(Store s) {
        StoreDTOs dto = new StoreDTOs();
        dto.setStoreId(s.getStoreId());
        dto.setName(s.getName());
        dto.setLocation(s.getLocation());
        dto.setCategory(s.getCategory());
        dto.setOwnerId(s.getOwner() != null ? s.getOwner().getUserId() : null);
        return dto;
    }
}
