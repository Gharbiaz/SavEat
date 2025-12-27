package tn.sesame.saveat.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.sesame.saveat.DTO.ProductDTOs;
import tn.sesame.saveat.entity.Product;
import tn.sesame.saveat.entity.Store;
import tn.sesame.saveat.repository.ProductRepository;
import tn.sesame.saveat.repository.StoreRepository;
import tn.sesame.saveat.exceptions.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {
    private final ProductRepository productRepository;
    private final StoreRepository storeRepository;

    @Override
    public ProductDTOs createProduct(ProductDTOs dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setExpirationDate(dto.getExpirationDate());
        product.setOriginalPrice(dto.getOriginalPrice());
        product.setDiscountedPrice(dto.getDiscountedPrice());
        product.setQuantity(dto.getQuantity() != null ? dto.getQuantity() : 0);
        if (dto.getStoreId() != null) {
            Store store = storeRepository.findById(dto.getStoreId())
                .orElseThrow(() -> new ResourceNotFoundException("Store not found"));
            product.setStore(store);
        }
        Product saved = productRepository.save(product);
        return toDto(saved);
    }

    @Override
    public ProductDTOs getProductById(Long id) {
        Product p = productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return toDto(p);
    }

    @Override
    public List<ProductDTOs> getAllProducts() {
        return productRepository.findAll().stream()
            .map(this::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public ProductDTOs updateProduct(Long id, ProductDTOs dto) {
        Product p = productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        if (dto.getName() != null) p.setName(dto.getName());
        if (dto.getCategory() != null) p.setCategory(dto.getCategory());
        if (dto.getExpirationDate() != null) p.setExpirationDate(dto.getExpirationDate());
        if (dto.getOriginalPrice() != null) p.setOriginalPrice(dto.getOriginalPrice());
        if (dto.getDiscountedPrice() != null) p.setDiscountedPrice(dto.getDiscountedPrice());
        if (dto.getQuantity() != null) p.setQuantity(dto.getQuantity());
        if (dto.getStoreId() != null) {
            Store store = storeRepository.findById(dto.getStoreId())
                .orElseThrow(() -> new ResourceNotFoundException("Store not found"));
            p.setStore(store);
        }
        Product saved = productRepository.save(p);
        return toDto(saved);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found");
        }
        productRepository.deleteById(id);
    }

    private ProductDTOs toDto(Product p) {
        ProductDTOs dto = new ProductDTOs();
        dto.setProductId(p.getProductId());
        dto.setName(p.getName());
        dto.setCategory(p.getCategory());
        dto.setExpirationDate(p.getExpirationDate());
        dto.setOriginalPrice(p.getOriginalPrice());
        dto.setDiscountedPrice(p.getDiscountedPrice());
        dto.setQuantity(p.getQuantity());
        dto.setStoreId(p.getStore() != null ? p.getStore().getStoreId() : null);
        return dto;
    }
}
