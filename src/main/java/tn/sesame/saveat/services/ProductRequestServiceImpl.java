package tn.sesame.saveat.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.sesame.saveat.DTO.ProductRequestDTOs;
import tn.sesame.saveat.entity.ProductRequest;
import tn.sesame.saveat.entity.RequestStatus;
import tn.sesame.saveat.entity.User;
import tn.sesame.saveat.entity.Product;
import tn.sesame.saveat.repository.ProductRequestRepository;
import tn.sesame.saveat.repository.UserRepository;
import tn.sesame.saveat.repository.ProductRepository;
import tn.sesame.saveat.exceptions.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductRequestServiceImpl implements IProductRequestService {
    private final ProductRequestRepository repository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    public ProductRequestDTOs createRequest(ProductRequestDTOs dto) {
        ProductRequest pr = new ProductRequest();
        pr.setQuantity(dto.getQuantity());
        pr.setRequestDate(dto.getRequestDate());
        if (dto.getUserId() != null) pr.setUser(userRepository.findById(dto.getUserId()).orElseThrow(() -> new ResourceNotFoundException("User not found")));
        if (dto.getProductId() != null) pr.setProduct(productRepository.findById(dto.getProductId()).orElseThrow(() -> new ResourceNotFoundException("Product not found")));
        ProductRequest saved = repository.save(pr);
        return toDto(saved);
    }

    @Override
    public ProductRequestDTOs getRequestById(Long id) {
        ProductRequest pr = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Request not found"));
        return toDto(pr);
    }

    @Override
    public List<ProductRequestDTOs> getAllRequests() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public ProductRequestDTOs updateRequest(Long id, ProductRequestDTOs dto) {
        ProductRequest pr = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Request not found"));
        if (dto.getQuantity() != null) pr.setQuantity(dto.getQuantity());
        if (dto.getStatus() != null) pr.setStatus(RequestStatus.valueOf(dto.getStatus()));
        ProductRequest saved = repository.save(pr);
        return toDto(saved);
    }

    @Override
    public void deleteRequest(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Request not found");
        repository.deleteById(id);
    }

    private ProductRequestDTOs toDto(ProductRequest pr) {
        ProductRequestDTOs dto = new ProductRequestDTOs();
        dto.setRequestId(pr.getRequestId());
        dto.setQuantity(pr.getQuantity());
        dto.setRequestDate(pr.getRequestDate());
        dto.setUserId(pr.getUser() != null ? pr.getUser().getUserId() : null);
        dto.setProductId(pr.getProduct() != null ? pr.getProduct().getProductId() : null);
        dto.setStatus(pr.getStatus() != null ? pr.getStatus().name() : null);
        return dto;
    }
}
