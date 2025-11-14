package org.example.repository;

import org.example.entity.Post;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepo {
    void createPost(Long userId, Post post);
    Post getPostByID(Long id);
    List<Post> getAllPost();
    void updatePost(Long id, Post post);
    void deletePost(Long Id);
}