package org.example;

import org.example.entity.Comment;
import org.example.entity.Post;
import org.example.entity.User;
import org.example.service.CommentService;
import org.example.service.Impl.CommentServiceImpl;
import org.example.service.Impl.PostServiceImpl;
import org.example.service.Impl.UserServiceImpl;
import org.example.service.PostService;
import org.example.service.UserService;

import java.time.LocalDate;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {

//        Создание user
        UserService userService = new UserServiceImpl();
        userService.createUser(new User("Ben", "Tomson", "ben@gmail.com", "ben123", "+9996574638",
                LocalDate.of(1998,3,23)));
//        Создание post
        PostService postService = new PostServiceImpl();
        postService.createPost(1L, new Post("photoCat", "cute cat"));
        postService.createPost(1L, new Post("photoDog", "cute dog"));
//        Создание comment
        CommentService commentService = new CommentServiceImpl();
        commentService.crateComment(1L, 1L, new Comment("Ohh!"));
        commentService.crateComment(1L, 1L, new Comment("Ha"));

//        Удаление user и всех кто с ним связан (post,comment)
        userService.deleteUser(1L);

//        Удаление post и всех кто с ним связан (comment)
        postService.deletePost(1L);
    }
}
