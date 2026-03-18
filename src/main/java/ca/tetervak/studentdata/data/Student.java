package ca.tetervak.studentdata.data;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Student {
    @Id
    private String id;

    private String name;
    private int age;
    private boolean isEnrolled;
    private double gpa;
    private String email;

}
