import java.util.*;

public class InMemoryGradeRepository implements GradeRepository {
    private final List<Grade> data = new ArrayList<>();

    public void save(Grade g) {
        data.add(g);
    }

    public List<Grade> findAll() {
        return List.copyOf(data);
    }

    public List<Grade> findByStudentId(String id) {
        return data.stream().filter(g -> g.getStudent().getId().equals(id)).toList();
    }
}
