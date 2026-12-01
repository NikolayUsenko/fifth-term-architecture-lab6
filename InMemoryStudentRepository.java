import java.util.*;

public class InMemoryStudentRepository implements StudentRepository {
    private final Map<String, Student> data = new LinkedHashMap<>();

    public void save(Student s) {
        if (data.putIfAbsent(s.getId(), s) != null)
            throw new DuplicateEntityException("Студент уже существует: " + s.getId());
    }

    public Optional<Student> findById(String id) {
        return Optional.ofNullable(data.get(id));
    }

    public List<Student> findAll() {
        return List.copyOf(data.values());
    }
}
