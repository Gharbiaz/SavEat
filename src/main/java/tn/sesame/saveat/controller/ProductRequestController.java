package tn.sesame.saveat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.sesame.saveat.DTO.ProductRequestDTOs;
import tn.sesame.saveat.services.IProductRequestService;

import java.util.List;

@RestController
@RequestMapping("/api/product-requests")
@RequiredArgsConstructor
public class ProductRequestController {
    private final IProductRequestService service;
    @GetMapping
    public ResponseEntity<List<ProductRequestDTOs>> list() {
        return ResponseEntity.ok(service.getAllRequests());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductRequestDTOs> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getRequestById(id));
    }

    @PostMapping
    public ResponseEntity<ProductRequestDTOs> create(@RequestBody ProductRequestDTOs dto) {
        return ResponseEntity.ok(service.createRequest(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductRequestDTOs> update(@PathVariable Long id, @RequestBody ProductRequestDTOs dto) {
        return ResponseEntity.ok(service.updateRequest(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.deleteRequest(id);
        return ResponseEntity.ok().build();
    }
}
