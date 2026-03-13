package iuh.coursemanagement.technical.controller;

import iuh.coursemanagement.technical.entity.CourseEntity;
import iuh.coursemanagement.technical.entity.EnrollmentEntity;
import iuh.coursemanagement.technical.entity.StudentEntity;
import iuh.coursemanagement.technical.service.CourseManagementService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/technical")
public class CourseManagementController {
    private final CourseManagementService courseManagementService;

    public CourseManagementController(CourseManagementService courseManagementService) {
        this.courseManagementService = courseManagementService;
    }

    @GetMapping("/students")
    public List<StudentEntity> getStudents() {
        return courseManagementService.getStudents();
    }

    @PostMapping("/students")
    public StudentEntity createStudent(@RequestBody CreateStudentRequest request) {
        return courseManagementService.createStudent(request.name(), request.email());
    }

    @GetMapping("/courses")
    public List<CourseEntity> getCourses() {
        return courseManagementService.getCourses();
    }

    @PostMapping("/courses")
    public CourseEntity createCourse(@RequestBody CreateCourseRequest request) {
        return courseManagementService.createCourse(request.title(), request.credits());
    }

    @GetMapping("/enrollments")
    public List<EnrollmentEntity> getEnrollments() {
        return courseManagementService.getEnrollments();
    }

    @PostMapping("/enrollments")
    public EnrollmentEntity createEnrollment(@RequestBody CreateEnrollmentRequest request) {
        return courseManagementService.createEnrollment(request.studentId(), request.courseId());
    }

    public record CreateStudentRequest(String name, String email) {
    }

    public record CreateCourseRequest(String title, int credits) {
    }

    public record CreateEnrollmentRequest(long studentId, long courseId) {
    }
}
