package org.example.repository.Impl;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.example.config.HibernateConfig;
import org.example.entity.Comment;
import org.example.entity.Post;
import org.example.entity.User;
import org.example.repository.CommentRepo;
import org.hibernate.HibernateException;

import java.time.LocalDate;
import java.util.List;

public class CommentRepoImpl implements CommentRepo {
    private final EntityManagerFactory entityManagerFactory = HibernateConfig.getEntityManagerFactory().getEntityManagerFactory();

    @Override
    public void crateComment(Long userIs, Long postId, Comment comment) {
        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            entityManager.getTransaction().begin();
            User user = entityManager.find(User.class, userIs);
            Post post = entityManager.find(Post.class, postId);
            Comment comment1 = new Comment();
            comment1.setCommentText(comment.getCommentText());
            comment1.setCreateDate(LocalDate.now());
//            add to post
            post.getComments().add(comment);
            comment1.setPost(post);
//            add to user
            post.setUser(user);
            user.getComments().add(comment1);
            entityManager.persist(comment1);
            entityManager.getTransaction().commit();
        } catch (HibernateException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Comment getCommentByID(Long id) {
        Comment comment = new Comment()
        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            comment = entityManager.find(Comment.class, id);
            entityManager.getTransaction().commit();
            entityManager.close();
        } catch (HibernateException e) {
            System.out.println(e.getMessage());

        }
        return comment;
    }

    @Override
    public List<Comment> getAllComment() {
        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            entityManager.getTransaction().begin();
            List<Comment> comments = entityManager.createQuery("select  c from Comment c", Comment.class).getResultList();
            entityManager.getTransaction().commit();
            return comments;
        } catch (HibernateException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }


    @Override
    public void updateComment(Long id, Comment comment) {
        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            entityManager.getTransaction().begin();
            Comment comment1 = entityManager.find(Comment.class, id);
            comment1.setCommentText(comment.getCommentText());
            comment1.setCreateDate(LocalDate.now());
            entityManager.getTransaction().commit();
        }catch (HibernateException e) {
            System.out.println(e.getMessage());

        }

    }


    @Override
    public void deleteComment(Long commentId) {
        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            entityManager.getTransaction().begin();
            Comment comment = entityManager.find(Comment.class, commentId);
            entityManager.remove(comment);
            entityManager.getTransaction().commit();
        }catch (HibernateException e){
            System.out.println(e.getMessage());
        }

    }
}