package iuh.coursemanagement.technical.repository;

import iuh.coursemanagement.technical.entity.CourseEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TechnicalCourseRepository {
    private final Map<Long, CourseEntity> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public List<CourseEntity> findAll() {
        return new ArrayList<>(store.values());
    }

    public CourseEntity save(CourseEntity course) {
        long id = course.id() == null ? sequence.incrementAndGet() : course.id();
        CourseEntity toSave = new CourseEntity(id, course.title(), course.credits());
        store.put(id, toSave);
        return toSave;
    }

    public boolean existsById(long id) {
        return store.containsKey(id);
    }
}
