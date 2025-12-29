package tn.sesame.saveat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.sesame.saveat.DTO.GoodDealDTOs;
import tn.sesame.saveat.services.IGoodDealService;

import java.util.List;

@RestController
@RequestMapping("/api/good-deals")
@RequiredArgsConstructor
public class GoodDealController {
    private final IGoodDealService service;

    @GetMapping
    public ResponseEntity<List<GoodDealDTOs>> list() {
        return ResponseEntity.ok(service.getAllGoodDeals());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GoodDealDTOs> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getGoodDealById(id));
    }

    @PostMapping
    public ResponseEntity<GoodDealDTOs> create(@RequestBody GoodDealDTOs dto) {
        return ResponseEntity.ok(service.createGoodDeal(dto));
    }

    @GetMapping("/nearby")
    public ResponseEntity<List<GoodDealDTOs>> getNearby(@RequestParam Double lat,
            @RequestParam Double lon,
            @RequestParam Double radius) {
        return ResponseEntity.ok(service.findNearby(lat, lon, radius));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GoodDealDTOs> update(@PathVariable Long id, @RequestBody GoodDealDTOs dto) {
        return ResponseEntity.ok(service.updateGoodDeal(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.deleteGoodDeal(id);
        return ResponseEntity.ok().build();
    }
}
