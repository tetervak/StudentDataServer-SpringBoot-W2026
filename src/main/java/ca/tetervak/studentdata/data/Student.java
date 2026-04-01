package ca.tetervak.studentdata.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Student {
    @Id @NotBlank
    private String id;

    @NotBlank
    private String name;

    @Min(0)
    private int age;

    @JsonProperty("enrolled")
    private boolean isEnrolled;

    @Min(0)
    private double gpa;

    @NotBlank
    private String email;

}
