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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import jakarta.validation.Valid;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(value = "/api/students", produces = "application/json")
@Tag(name = "Students", description = "Endpoints for managing student data")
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


    @PostMapping(produces = "application/json")
    @Operation(summary = "Create a new student record", description = "Creates a new student record entry")
    public Student createStudent(@RequestBody @Valid Student student) {
        log.trace("createStudent() is called with student={}", student);
        return studentRepository.save(student);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing student record", description = "Updates an existing student record entry")
    public ResponseEntity<Student> updateStudent(@PathVariable String id, @Valid @RequestBody Student student)
            throws  NoResourceFoundException {
        log.trace("updateStudent() is called with id={} and student={}", id, student);
        return studentRepository.findById(id)
                .map(existingStudent -> {
                    existingStudent.setName(student.getName());
                    existingStudent.setAge(student.getAge());
                    existingStudent.setEnrolled(student.isEnrolled());
                    existingStudent.setGpa(student.getGpa());
                    existingStudent.setEmail(student.getEmail());
                    Student updatedCity = studentRepository.save(existingStudent);
                    return ResponseEntity.ok(updatedCity);
                })
                .orElseThrow(() -> new NoResourceFoundException(HttpMethod.GET, null, "/api/cities/" + id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a student record by ID", description = "Deletes a student record with the specified ID")
    public  ResponseEntity<Void> deleteStudent(@PathVariable String id) throws  NoResourceFoundException {
        log.trace("deleteStudent() is called with id={}", id);
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            throw  new NoResourceFoundException(HttpMethod.GET, null, "/api/cities/" + id);
        }
    }


}
