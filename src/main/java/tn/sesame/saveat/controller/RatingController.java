package tn.sesame.saveat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.sesame.saveat.DTO.RatingDTOs;
import tn.sesame.saveat.services.IRatingService;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {
    private final IRatingService service;

    @GetMapping
    public ResponseEntity<List<RatingDTOs>> list() {
        return ResponseEntity.ok(service.getAllRatings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RatingDTOs> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getRatingById(id));
    }

    @PostMapping
    public ResponseEntity<RatingDTOs> create(@RequestBody RatingDTOs dto) {
        return ResponseEntity.ok(service.createRating(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RatingDTOs> update(@PathVariable Long id, @RequestBody RatingDTOs dto) {
        return ResponseEntity.ok(service.updateRating(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.deleteRating(id);
        return ResponseEntity.ok().build();
    }
}
