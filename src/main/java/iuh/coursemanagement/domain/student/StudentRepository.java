package iuh.coursemanagement.domain.student;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentRepository {
    private final Map<Long, Student> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public List<Student> findAll() {
        return new ArrayList<>(store.values());
    }

    public Student save(Student student) {
        long id = student.id() == null ? sequence.incrementAndGet() : student.id();
        Student toSave = new Student(id, student.name(), student.email());
        store.put(id, toSave);
        return toSave;
    }

    public boolean existsById(long id) {
        return store.containsKey(id);
    }
}
