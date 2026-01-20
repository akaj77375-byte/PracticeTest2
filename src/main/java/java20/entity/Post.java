package java20.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "posts")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String image;
    String description;
    LocalDate created;
    @ManyToMany(mappedBy = "post",cascade =CascadeType.ALL)
    List<Comment> comments;
    @ManyToOne(cascade = {CascadeType.DETACH,CascadeType.REFRESH,CascadeType.MERGE})
    User user;

    public Post(String image, String description, LocalDate created, List<Comment> comments, User user) {
        this.image = image;
        this.description = description;
        this.created = created;
        this.comments = comments;
        this.user = user;
    }
}
