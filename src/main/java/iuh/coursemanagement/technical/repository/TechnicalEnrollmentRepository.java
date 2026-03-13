package iuh.coursemanagement.technical.repository;

import iuh.coursemanagement.technical.entity.EnrollmentEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TechnicalEnrollmentRepository {
    private final Map<Long, EnrollmentEntity> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public List<EnrollmentEntity> findAll() {
        return new ArrayList<>(store.values());
    }

    public EnrollmentEntity save(EnrollmentEntity enrollment) {
        long id = enrollment.id() == null ? sequence.incrementAndGet() : enrollment.id();
        EnrollmentEntity toSave = new EnrollmentEntity(id, enrollment.studentId(), enrollment.courseId(), enrollment.status());
        store.put(id, toSave);
        return toSave;
    }
}
