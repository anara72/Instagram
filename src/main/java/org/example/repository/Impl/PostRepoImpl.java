package org.example.repository.Impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.example.config.HibernateConfig;
import org.example.entity.Post;
import org.example.entity.User;
import org.example.repository.PostRepo;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import java.time.LocalDate;
import java.util.List;

public class PostRepoImpl implements PostRepo {
    private final EntityManagerFactory entityManagerFactory = HibernateConfig.getEntityManagerFactory().getEntityManagerFactory();

    @Override
    public void createPost(Long userId, Post post) {
        try (EntityManager entityManager = entityManagerFactory.createEntityManager()){
            entityManager.getTransaction().begin();
            User user = entityManager.find(User.class, userId);
            Post post1 = new Post();
            post1.setImageUrl(post.getImageUrl());
            post1.setDescription(post.getDescription());
            post1.setCreateDate(LocalDate.now());
            post1.setUser(user);
            user.getPosts().add(post);
            entityManager.persist(post1);
            entityManager.getTransaction().commit();
        }catch (HibernateException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Post getPostByID(Long id) {
        Post post = new Post();
        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            post = entityManager.find(Post.class, id);
            entityManager.close();
        }catch (HibernateException e){
            System.out.println(e.getMessage());

        }
        return post;
    }

    @Override
    public List<Post> getAllPost() {
        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            entityManager.getTransaction().begin();
            List<Post> posts = entityManager.createQuery("select p from Post p", Post.class).getResultList();
            entityManager.close();
            return posts;
        }catch (HibernateException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public void updatePost(Long id, Post post) {
        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            entityManager.getTransaction().begin();
            Post post1 = entityManager.find(Post.class, id);
            post1.setImageUrl(post.getImageUrl());
            post1.setDescription(post.getDescription());
            post1.setCreateDate(LocalDate.now());
            entityManager.getTransaction().commit();
            entityManager.close();
        }catch (HibernateException e){
            System.out.println(e.getMessage());
        }

        }

    }


    @Override
    public void deletePost(Long Id) {
         try (EntityManager entityManager = entityManagerFactory.createEntityManager()){
            entityManager.getTransaction().begin();
            Post post = entityManager.find(Post.class, Id);
            User user = post.getUser();
            user.setComments(null);
            post.setUser(null);
            entityManager.remove(post);
            entityManager.getTransaction().commit();
            System.out.println("Success");
        }catch (HibernateException e) {
            System.out.println(e.getMessage());
        }
    }

