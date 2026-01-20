package java20.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "comments")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)


public class Comment {
    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String text;
    LocalDate comment_date;
    @ManyToMany(cascade ={ CascadeType.DETACH,CascadeType.REFRESH,CascadeType.MERGE})
    List<Post> post;
    @ManyToOne(cascade ={ CascadeType.DETACH,CascadeType.REFRESH,CascadeType.MERGE})
    User user;

    public Comment(String text, LocalDate comment_date, List<Post> post, User user) {
        this.text = text;
        this.comment_date = comment_date;
        this.post = post;
        this.user = user;
    }
}
