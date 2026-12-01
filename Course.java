import java.util.ArrayList;
import java.util.List;

public abstract class Course {
    private final String id;
    private String name;
    private Teacher teacher;
    private int credits;
    private final List<Student> students = new ArrayList<>();

    protected Course(String id, String name, Teacher teacher, int credits) {
        if (id == null || id.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("ID и название курса обязательны");
        if (credits <= 0)
            throw new IllegalArgumentException("Кредиты должны быть положительными");
        this.id = id;
        this.name = name;
        this.teacher = teacher;
        this.credits = credits;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public int getCredits() {
        return credits;
    }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Название курса обязательно");
        this.name = name;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public void setCredits(int credits) {
        if (credits <= 0)
            throw new IllegalArgumentException("Кредиты должны быть положительными");
        this.credits = credits;
    }

    public List<Student> getStudents() {
        return List.copyOf(students);
    }

    public boolean isEnrolled(Student student) {
        return students.contains(student);
    }

    public void enroll(Student student) {
        if (student == null)
            throw new IllegalArgumentException("Студент обязателен");
        if (!students.contains(student))
            students.add(student);
    }

    public boolean isTaughtBy(String teacherId) {
        return teacher != null && teacher.getId().equals(teacherId);
    }

    public abstract String getCourseType();

    @Override
    public String toString() {
        return name + " (" + getCourseType() + ", " + credits + " кр.)";
    }
}
