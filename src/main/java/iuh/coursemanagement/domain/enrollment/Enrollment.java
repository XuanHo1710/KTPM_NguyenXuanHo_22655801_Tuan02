package iuh.coursemanagement.domain.enrollment;

public record Enrollment(Long id, long studentId, long courseId, String status) {
}
