package iuh.coursemanagement.domain.enrollment;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class EnrollmentRepository {
    private final Map<Long, Enrollment> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public List<Enrollment> findAll() {
        return new ArrayList<>(store.values());
    }

    public Enrollment save(Enrollment enrollment) {
        long id = enrollment.id() == null ? sequence.incrementAndGet() : enrollment.id();
        Enrollment toSave = new Enrollment(id, enrollment.studentId(), enrollment.courseId(), enrollment.status());
        store.put(id, toSave);
        return toSave;
    }
}
