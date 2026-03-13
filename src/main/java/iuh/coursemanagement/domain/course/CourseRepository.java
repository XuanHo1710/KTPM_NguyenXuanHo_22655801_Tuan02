package iuh.coursemanagement.domain.course;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CourseRepository {
    private final Map<Long, Course> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public List<Course> findAll() {
        return new ArrayList<>(store.values());
    }

    public Course save(Course course) {
        long id = course.id() == null ? sequence.incrementAndGet() : course.id();
        Course toSave = new Course(id, course.title(), course.credits());
        store.put(id, toSave);
        return toSave;
    }

    public boolean existsById(long id) {
        return store.containsKey(id);
    }
}
