package tn.sesame.saveat.services;

import tn.sesame.saveat.DTO.ProductRequestDTOs;
import java.util.List;

public interface IProductRequestService {
    ProductRequestDTOs createRequest(ProductRequestDTOs dto);
    ProductRequestDTOs getRequestById(Long id);
    List<ProductRequestDTOs> getAllRequests();
    ProductRequestDTOs updateRequest(Long id, ProductRequestDTOs dto);
    void deleteRequest(Long id);
}
