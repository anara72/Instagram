package org.example.entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;
@Entity
@Table(name = "posts")

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Post {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    Long id;
    String imageUrl;
    String description;
    LocalDate createDate;
    @ManyToOne(cascade = {
            CascadeType.REMOVE,
            CascadeType.MERGE,
            CascadeType.PERSIST,
            CascadeType.REFRESH})
    User user;
    @OneToMany(mappedBy = "post", cascade = {
            CascadeType.DETACH,
            CascadeType.MERGE,
            CascadeType.REFRESH,
            CascadeType.REMOVE})
    List<Comment> comments;

    public Post(String imageUrl, String description) {
        this.imageUrl = imageUrl;
        this.description = description;
    }
}
