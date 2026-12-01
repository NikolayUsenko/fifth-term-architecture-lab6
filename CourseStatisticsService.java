import java.util.List;

public class CourseStatisticsService {
    private final CourseRepository courses;
    private final GradeRepository grades;

    public CourseStatisticsService(CourseRepository courses, GradeRepository grades) {
        this.courses = courses;
        this.grades = grades;
    }

    public CourseStatistics getStatistics(String id) {
        Course c = courses.findById(id).orElseThrow(() -> new EntityNotFoundException("Курс не найден: " + id));
        List<Grade> selected = grades.findAll().stream().filter(g -> g.getCourse().getId().equals(id)).toList();
        double avg = selected.stream().mapToInt(Grade::getValue).average().orElse(0.0);
        return new CourseStatistics(c, avg, selected.size());
    }
}
