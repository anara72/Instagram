package org.example.service;

import org.example.entity.Post;
import org.example.entity.User;

import java.util.List;

public interface PostService {
    void createPost(Long userId, Post post);
    Post getPostByID(Long id);
    List<Post> getAllPost();
    void updatePost(Long id, Post post);
    void deleteUser(Long id);
}

