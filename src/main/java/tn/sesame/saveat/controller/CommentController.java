package tn.sesame.saveat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.sesame.saveat.DTO.CommentDTOs;
import tn.sesame.saveat.services.ICommentService;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {
    private final ICommentService service;

    @GetMapping
    public ResponseEntity<List<CommentDTOs>> list() {
        return ResponseEntity.ok(service.getAllComments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommentDTOs> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCommentById(id));
    }

    @PostMapping
    public ResponseEntity<CommentDTOs> create(@RequestBody CommentDTOs dto) {
        return ResponseEntity.ok(service.createComment(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommentDTOs> update(@PathVariable Long id, @RequestBody CommentDTOs dto) {
        return ResponseEntity.ok(service.updateComment(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.deleteComment(id);
        return ResponseEntity.ok().build();
    }
}
