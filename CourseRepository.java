import java.util.List;
import java.util.Optional;

public interface CourseRepository {
    void save(Course course);

    Optional<Course> findById(String id);

    List<Course> findAll();
}
