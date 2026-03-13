package iuh.coursemanagement.domain.course;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAll() {
        return courseRepository.findAll();
    }

    public Course create(String title, int credits) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Course title is required");
        }
        if (credits < 1) {
            throw new IllegalArgumentException("Credits must be >= 1");
        }
        return courseRepository.save(new Course(null, title, credits));
    }

    public boolean exists(long courseId) {
        return courseRepository.existsById(courseId);
    }
}
