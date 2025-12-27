package tn.sesame.saveat.services;

import tn.sesame.saveat.DTO.ProductDTOs;
import java.util.List;

public interface IProductService {
    ProductDTOs createProduct(ProductDTOs dto);
    ProductDTOs getProductById(Long id);
    List<ProductDTOs> getAllProducts();
    ProductDTOs updateProduct(Long id, ProductDTOs dto);
    void deleteProduct(Long id);
}
