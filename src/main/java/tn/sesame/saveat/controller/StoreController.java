package tn.sesame.saveat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.sesame.saveat.DTO.StoreDTOs;
import tn.sesame.saveat.services.IStoreService;

import java.util.List;

@RestController
@RequestMapping("/api/stores")
@RequiredArgsConstructor
public class StoreController {
    private final IStoreService storeService;

    @GetMapping
    public ResponseEntity<List<StoreDTOs>> list() {
        return ResponseEntity.ok(storeService.getAllStores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StoreDTOs> getById(@PathVariable Long id) {
        return ResponseEntity.ok(storeService.getStoreById(id));
    }

    @PostMapping
    public ResponseEntity<StoreDTOs> create(@RequestBody StoreDTOs dto) {
        return ResponseEntity.ok(storeService.createStore(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StoreDTOs> update(@PathVariable Long id, @RequestBody StoreDTOs dto) {
        return ResponseEntity.ok(storeService.updateStore(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        storeService.deleteStore(id);
        return ResponseEntity.ok().build();
    }
}
