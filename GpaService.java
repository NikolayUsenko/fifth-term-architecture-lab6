import java.util.List;

public class GpaService {
    private final StudentRepository students;
    private final GradeRepository grades;
    private final GpaCalculator calculator;

    public GpaService(StudentRepository students, GradeRepository grades, GpaCalculator calculator) {
        this.students = students;
        this.grades = grades;
        this.calculator = calculator;
    }

    public double calculateGpa(String studentId) {
        students.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Студент не найден: " + studentId));
        List<Grade> list = grades.findByStudentId(studentId);
        if (list.isEmpty()) {
            return 0.0;
        }
        return calculator.calculate(list);
    }
}
