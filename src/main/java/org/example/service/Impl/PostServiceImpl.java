package org.example.service.Impl;

import org.example.entity.Post;
import org.example.repository.Impl.PostRepoImpl;
import org.example.repository.PostRepo;
import org.example.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {
    @Autowired
    private final PostRepo postRepo = new PostRepoImpl();

    @Override
    public void createPost(Long userId, Post post) {
        postRepo.createPost(userId, post);
    }

    @Override
    public Post getPostByID(Long id) {
        postRepo.getPostByID(id);
        return null;
    }

    @Override
    public List<Post> getAllPost() {
        return postRepo.getAllPost();
    }

    @Override
    public void updatePost(Long id, Post post) {
        postRepo.updatePost(id, post);

    }

    @Override
    public void deleteUser(Long id) {
        postRepo.deletePost(id);

    }


}
