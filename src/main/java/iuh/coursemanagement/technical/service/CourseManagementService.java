package iuh.coursemanagement.technical.service;

import iuh.coursemanagement.technical.entity.CourseEntity;
import iuh.coursemanagement.technical.entity.EnrollmentEntity;
import iuh.coursemanagement.technical.entity.StudentEntity;
import iuh.coursemanagement.technical.repository.TechnicalCourseRepository;
import iuh.coursemanagement.technical.repository.TechnicalEnrollmentRepository;
import iuh.coursemanagement.technical.repository.TechnicalStudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseManagementService {
    private final TechnicalStudentRepository studentRepository;
    private final TechnicalCourseRepository courseRepository;
    private final TechnicalEnrollmentRepository enrollmentRepository;

    public CourseManagementService(
            TechnicalStudentRepository studentRepository,
            TechnicalCourseRepository courseRepository,
            TechnicalEnrollmentRepository enrollmentRepository
    ) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<StudentEntity> getStudents() {
        return studentRepository.findAll();
    }

    public StudentEntity createStudent(String name, String email) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name is required");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Student email is required");
        }
        return studentRepository.save(new StudentEntity(null, name, email));
    }

    public List<CourseEntity> getCourses() {
        return courseRepository.findAll();
    }

    public CourseEntity createCourse(String title, int credits) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Course title is required");
        }
        if (credits < 1) {
            throw new IllegalArgumentException("Credits must be >= 1");
        }
        return courseRepository.save(new CourseEntity(null, title, credits));
    }

    public List<EnrollmentEntity> getEnrollments() {
        return enrollmentRepository.findAll();
    }

    public EnrollmentEntity createEnrollment(long studentId, long courseId) {
        if (!studentRepository.existsById(studentId)) {
            throw new IllegalArgumentException("Student does not exist");
        }
        if (!courseRepository.existsById(courseId)) {
            throw new IllegalArgumentException("Course does not exist");
        }
        return enrollmentRepository.save(new EnrollmentEntity(null, studentId, courseId, "ENROLLED"));
    }
}
