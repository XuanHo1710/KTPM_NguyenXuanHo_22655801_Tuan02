package iuh.coursemanagement.domain.enrollment;

import iuh.coursemanagement.domain.course.CourseService;
import iuh.coursemanagement.domain.student.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            StudentService studentService,
            CourseService courseService
    ) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public List<Enrollment> getAll() {
        return enrollmentRepository.findAll();
    }

    public Enrollment create(long studentId, long courseId) {
        if (!studentService.exists(studentId)) {
            throw new IllegalArgumentException("Student does not exist");
        }
        if (!courseService.exists(courseId)) {
            throw new IllegalArgumentException("Course does not exist");
        }
        return enrollmentRepository.save(new Enrollment(null, studentId, courseId, "ENROLLED"));
    }
}
