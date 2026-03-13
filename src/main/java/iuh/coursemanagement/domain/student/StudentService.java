package iuh.coursemanagement.domain.student;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    public Student create(String name, String email) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name is required");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Student email is required");
        }
        return studentRepository.save(new Student(null, name, email));
    }

    public boolean exists(long studentId) {
        return studentRepository.existsById(studentId);
    }
}
