package tn.sesame.saveat.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.sesame.saveat.DTO.CommentDTOs;
import tn.sesame.saveat.entity.Comment;
import tn.sesame.saveat.entity.User;
import tn.sesame.saveat.entity.GoodDeal;
import tn.sesame.saveat.repository.CommentRepository;
import tn.sesame.saveat.repository.UserRepository;
import tn.sesame.saveat.repository.GoodDealRepository;
import tn.sesame.saveat.exceptions.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements ICommentService {
    private final CommentRepository repository;
    private final UserRepository userRepository;
    private final GoodDealRepository goodDealRepository;

    @Override
    public CommentDTOs createComment(CommentDTOs dto) {
        Comment c = new Comment();
        c.setContent(dto.getContent());
        c.setTimestamp(dto.getTimestamp());
        if (dto.getUserId() != null) c.setUser(userRepository.findById(dto.getUserId()).orElseThrow(() -> new ResourceNotFoundException("User not found")));
        if (dto.getGoodDealId() != null) c.setGoodDeal(goodDealRepository.findById(dto.getGoodDealId()).orElseThrow(() -> new ResourceNotFoundException("GoodDeal not found")));
        Comment saved = repository.save(c);
        return toDto(saved);
    }

    @Override
    public CommentDTOs getCommentById(Long id) {
        Comment c = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Comment not found"));
        return toDto(c);
    }

    @Override
    public List<CommentDTOs> getAllComments() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public CommentDTOs updateComment(Long id, CommentDTOs dto) {
        Comment c = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Comment not found"));
        if (dto.getContent() != null) c.setContent(dto.getContent());
        Comment saved = repository.save(c);
        return toDto(saved);
    }

    @Override
    public void deleteComment(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Comment not found");
        repository.deleteById(id);
    }

    private CommentDTOs toDto(Comment c) {
        CommentDTOs dto = new CommentDTOs();
        dto.setCommentId(c.getCommentId());
        dto.setContent(c.getContent());
        dto.setTimestamp(c.getTimestamp());
        dto.setUserId(c.getUser() != null ? c.getUser().getUserId() : null);
        dto.setGoodDealId(c.getGoodDeal() != null ? c.getGoodDeal().getGoodDealId() : null);
        return dto;
    }
}
