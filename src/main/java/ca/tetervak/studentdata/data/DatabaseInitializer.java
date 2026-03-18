package ca.tetervak.studentdata.data;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;

@Slf4j
@Component
public class DatabaseInitializer {

    @Value("classpath:data/student-data.json")
    private Resource resourceFile;

    private final StudentRepository studentRepository;
    private final ObjectMapper objectMapper;

    public DatabaseInitializer(
            StudentRepository studentRepository,
            ObjectMapper objectMapper
    ) {
        this.studentRepository = studentRepository;
        this.objectMapper = objectMapper;
    }

    @PostConstruct
    public void init() {
        if (studentRepository.count() == 0) {
            try {
                InputStream inputStream = resourceFile.getInputStream();
                StudentData studentData = objectMapper.readValue(inputStream, StudentData.class);
                studentRepository.saveAll(studentData.getStudents());
            } catch (java.io.IOException e) {
                throw new RuntimeException("Failed to initialize database from JSON file", e);
            }
            log.info("Database initialized with {} student", studentRepository.count());
        }
    }

}
