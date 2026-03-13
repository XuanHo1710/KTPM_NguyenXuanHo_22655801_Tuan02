package iuh.coursemanagement.technical.repository;

import iuh.coursemanagement.technical.entity.StudentEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TechnicalStudentRepository {
    private final Map<Long, StudentEntity> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public List<StudentEntity> findAll() {
        return new ArrayList<>(store.values());
    }

    public StudentEntity save(StudentEntity student) {
        long id = student.id() == null ? sequence.incrementAndGet() : student.id();
        StudentEntity toSave = new StudentEntity(id, student.name(), student.email());
        store.put(id, toSave);
        return toSave;
    }

    public boolean existsById(long id) {
        return store.containsKey(id);
    }
}
