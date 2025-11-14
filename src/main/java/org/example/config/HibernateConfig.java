package org.example.config;

import jakarta.persistence.EntityManager;
import org.example.entity.Comment;
import org.example.entity.Post;
import org.example.entity.User;
import org.hibernate.HibernateException;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;

public class HibernateConfig {
    public static EntityManager getEntityManagerFactory() {
        try {
            Properties properties = new Properties();

            properties.put(Environment.JAKARTA_JDBC_USER, "org.postgresql.Driver");
            properties.put(Environment.JAKARTA_JDBC_URL, "jdbc:postgresql://localhost:5432/postgres");
            properties.put(Environment.JAKARTA_JDBC_USER, "postgres");
            properties.put(Environment.JAKARTA_JDBC_PASSWORD, "1234");
            properties.put(Environment.HBM2DDL_AUTO, "create");
            properties.put(Environment.DIALECT, "org.hibernate.dialect.PostgreSQLDialect");
            properties.put(Environment.SHOW_SQL, "true");

            Configuration configuration = new Configuration();
            configuration.addProperties(properties);
            configuration.addAnnotatedClass(User.class);
            configuration.addAnnotatedClass(Post.class);
            configuration.addAnnotatedClass(Comment.class);
            return configuration.buildSessionFactory().createEntityManager();
        } catch (HibernateException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
