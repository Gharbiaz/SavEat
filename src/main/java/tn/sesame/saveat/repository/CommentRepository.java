package tn.sesame.saveat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.sesame.saveat.entity.Comment;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
}
