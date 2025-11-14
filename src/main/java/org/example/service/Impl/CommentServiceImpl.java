package org.example.service.Impl;

import org.example.entity.Comment;
import org.example.repository.CommentRepo;
import org.example.repository.Impl.CommentRepoImpl;
import org.example.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {
    @Autowired
    private final CommentRepo commentRepo = new CommentRepoImpl();

    @Override
    public void crateComment(Long userIs, Long postId, Comment comment) {
        commentRepo.crateComment(userIs, postId, comment);
    }

    @Override
    public List<Comment> getAllCommentByPostID(Long id) {
         return commentRepo.getAllComment();
    }

    @Override
    public void updateCommint(Long id, Comment comment) {
        commentRepo.updateComment(id, comment);

    }

    @Override
    public void deleteUser(Long id) {
        commentRepo.deleteComment(id);

    }
}
