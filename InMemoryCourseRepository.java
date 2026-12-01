import java.util.*;

public class InMemoryCourseRepository implements CourseRepository {
    private final Map<String, Course> data = new LinkedHashMap<>();

    public void save(Course c) {
        if (data.putIfAbsent(c.getId(), c) != null)
            throw new DuplicateEntityException("Курс уже существует: " + c.getId());
    }

    public Optional<Course> findById(String id) {
        return Optional.ofNullable(data.get(id));
    }

    public List<Course> findAll() {
        return List.copyOf(data.values());
    }
}
