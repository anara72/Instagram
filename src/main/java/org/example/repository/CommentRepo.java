package org.example.repository;

import org.example.entity.Comment;
import org.example.entity.Post;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
    public interface CommentRepo {
        void crateComment(Long userIs, Long postId, Comment comment);
     Comment getCommentByID(Long id);
    List<Comment> getAllComment();
    void updateComment(Long id,  Comment comment);
        void deleteComment(Long commentId);

    }

