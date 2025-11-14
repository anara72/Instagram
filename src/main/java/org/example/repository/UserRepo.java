package org.example.repository;

import org.example.entity.Post;
import org.example.entity.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo {
    void createUser(User user);
    User getUserByID(Long id);
    List<User> getAllUser();
    void updateUser(Long id,User user);
    void deleteUser(Long id);
}

