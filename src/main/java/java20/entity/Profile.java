package java20.entity;

import jakarta.persistence.*;
import java20.enums.Gender;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Entity
@Table(name = "profiles")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String fullName;
    LocalDate dateOfBirth;
    @Enumerated(EnumType.STRING)
    Gender gender;
    String bio;
    @OneToOne(mappedBy = "profile",cascade = {CascadeType.DETACH,CascadeType.REFRESH,CascadeType.MERGE},orphanRemoval = false,fetch = FetchType.EAGER)
    User user;
}
