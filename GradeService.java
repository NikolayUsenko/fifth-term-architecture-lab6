import java.time.LocalDate;
import java.util.List;

public class GradeService {
    private final StudentRepository students;
    private final CourseRepository courses;
    private final GradeRepository grades;

    public GradeService(StudentRepository students, CourseRepository courses, GradeRepository grades) {
        this.students = students;
        this.courses = courses;
        this.grades = grades;
    }

    public Grade addGrade(String teacherId, String studentId, String courseId, int value, LocalDate date) {
        Student s = students.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Студент не найден: " + studentId));
        Course c = courses.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException("Курс не найден: " + courseId));
        if (!c.isTaughtBy(teacherId))
            throw new AccessDeniedException("Преподаватель " + teacherId + " не ведёт курс " + courseId);
        if (!c.isEnrolled(s))
            throw new NotEnrolledException("Студент не записан на курс: " + courseId);
        if (grades.findAll().stream()
                .anyMatch(g -> g.getStudent().getId().equals(studentId) && g.getCourse().getId().equals(courseId)))
            throw new DuplicateEntityException("Оценка для этого курса уже существует");
        Grade g;
        try {
            g = new Grade(s, c, value, date);
        } catch (IllegalArgumentException e) {
            throw new InvalidGradeException(e.getMessage());
        }
        grades.save(g);
        return g;
    }

    public List<Grade> getGradesForStudent(String id) {
        return grades.findByStudentId(id);
    }
}
