import java.time.LocalDate;

public class Grade {
    private final Student student;
    private final Course course;
    private final int value;
    private final LocalDate date;

    public Grade(Student student, Course course, int value, LocalDate date) {
        if (student == null || course == null)
            throw new IllegalArgumentException("Студент и курс обязательны");
        if (value < 2 || value > 5)
            throw new IllegalArgumentException("Оценка должна быть от 2 до 5");
        this.student = student;
        this.course = course;
        this.value = value;
        this.date = date == null ? LocalDate.now() : date;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public int getValue() {
        return value;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return student.getFullName() + " — " + course.getName() + ": " + value + " (" + date + ")";
    }
}
