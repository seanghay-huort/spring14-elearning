package co.istad.spring14elearning.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "instructor_profiles")
public class InstructorProfile {

    @Id
    @Column(name = "user_id")
    private String userId;

    private String biography;
    private String facebookLink;
    private String githubLink;
    private String jobTitle;
    private String phoneNumber;

    @OneToMany(mappedBy = "instructor")
    private List<Course> courses;

}

