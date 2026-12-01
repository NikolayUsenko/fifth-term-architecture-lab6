import java.util.List;

public interface GradeRepository {
    void save(Grade grade);

    List<Grade> findAll();

    List<Grade> findByStudentId(String studentId);
}
