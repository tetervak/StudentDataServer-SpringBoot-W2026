package ca.tetervak.studentdata.controller;

import ca.tetervak.studentdata.data.Student;
import ca.tetervak.studentdata.data.StudentRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(value = "/api/students", produces = "application/json")
@Tag(name = "Cities", description = "Endpoints for managing student data")
public class StudentDataController {

    private final StudentRepository studentRepository;

    public StudentDataController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping(produces = "application/json")
    @Operation(summary = "Retrieve all students", description = "Returns a list of all students")
    public List<Student> getAllStudents() {
        log.trace("getAllCities() is called");
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Retrieve a student by ID", description = "Returns a student data with the specified ID")
    @Parameters(
            @Parameter(name = "id", description = "The ID of the student to retrieve", required = true, example = "S005")
    )
    public ResponseEntity<Student> getStudentById(@PathVariable String id) throws NoResourceFoundException {
        log.trace("getStudentById() is called with id={}", id);
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new NoResourceFoundException(HttpMethod.GET, null, "/api/students/" + id));
    }


}
