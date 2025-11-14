package org.example.repository.Impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.example.config.HibernateConfig;
import org.example.entity.User;
import org.example.repository.UserRepo;
import org.hibernate.HibernateException;

import java.util.List;

public class UserRepoImpl implements UserRepo {
    private final EntityManagerFactory entityManagerFactory = HibernateConfig.getEntityManagerFactory().getEntityManagerFactory();

    @Override
    public void createUser(User user) {
        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            entityManager.getTransaction().begin();
            entityManager.persist(user);
            entityManager.getTransaction().commit();
            System.out.println("Success");
        }catch (HibernateException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public User getUserByID(Long id) {

      User user = new User();
        try{
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        user = entityManager.find(User.class,id);
        entityManager.close();
    }catch (HibernateException e){
        System.out.println(e.getMessage());
    }
        return user;
}

@Override
    public List<User> getAllUser() {
    try {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        entityManager.getTransaction().begin();
        List<User> users = entityManager.createQuery("select u from User u", User.class).getResultList();
        entityManager.close();
        return users;
    }catch (HibernateException e){
        System.out.println(e.getMessage());
    }
    return null;
}


    @Override
    public void updateUser(Long id, User user) {
        try{
            EntityManager entityManager = entityManagerFactory.createEntityManager();
            entityManager.getTransaction().begin();
            User user1= entityManager.find(User.class,id);
            user1.setFirstName(user.getFirstName());
            user1.setLastName(user.getLastName());
            user1.setEmail(user.getEmail());
            user.setPassword(user.getPassword());
            user1.setPhoneNumber(user.getPhoneNumber());
             user1.setDateOfBirth(user.getDateOfBirth());
            entityManager.getTransaction().commit();
        }catch (HibernateException e){
            System.out.println(e.getMessage());
        }

    }

    @Override
    public void deleteUser(Long id) {
        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            entityManager.getTransaction().begin();
            User user = entityManager.find(User.class, id);
            entityManager.remove(user);
            entityManager.getTransaction().commit();
            System.out.println("Success");
        }catch (HibernateException e) {
            System.out.println(e.getMessage());
        }
    }
}
