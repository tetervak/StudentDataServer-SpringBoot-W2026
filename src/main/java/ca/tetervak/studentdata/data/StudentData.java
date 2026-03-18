package ca.tetervak.studentdata.data;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class StudentData {

    private List<Student> students;
}
