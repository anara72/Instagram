package org.example.service;
import org.example.entity.Post;
import org.example.entity.User;

import java.util.List;

public interface UserService {
    void createUser(User user);
    Post getUserByID(Long id);
    List<User> getAllUser();
    void updateUser(Long id, User user);
    void deleteUser(Long id);
}
