package org.example.service;

import org.example.entity.Comment;
import org.example.entity.Post;
import org.example.entity.User;

import java.util.List;

public interface CommentService {
    void crateComment(Long userIs, Long postId, Comment comment);
    CommentgetPostByID(Long id);
    List<Comment> getAllCommentByPostID(Long id);
    void updateCommint(Long id, Comment comment);
    void deleteUser(Long id);
}

