package tn.sesame.saveat.services;

import java.util.List;
import tn.sesame.saveat.DTO.CommentDTOs;

public interface ICommentService {
    CommentDTOs createComment(CommentDTOs dto);
    CommentDTOs getCommentById(Long id);
    List<CommentDTOs> getAllComments();
    CommentDTOs updateComment(Long id, CommentDTOs dto);
    void deleteComment(Long id);
}
