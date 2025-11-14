package org.example.service.Impl;

import org.example.entity.Post;
import org.example.entity.User;
import org.example.repository.Impl.UserRepoImpl;
import org.example.repository.UserRepo;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserRepo userRepo = new UserRepoImpl();

    @Override
    public void createUser(User user) {
        userRepo.createUser(user);

    }

    @Override
    public Post getUserByID(Long id) {
        userRepo.getUserByID(id);
        return null;

    }

    @Override
    public List<User> getAllUser() {
       return userRepo.getAllUser();

    }

    @Override
    public void updateUser(Long id, User user) {
        userRepo.updateUser(id, user);

    }

    @Override
    public void deleteUser(Long id) {
        userRepo.deleteUser(id);

    }
}

