import java.util.ArrayList;
import java.util.List;

public class Department {
    private final String id;
    private String name;
    private final List<Teacher> teachers = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();

    public Department(String id, String name) {
        if (id == null || id.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("ID и название кафедры обязательны");
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Teacher> getTeachers() {
        return List.copyOf(teachers);
    }

    public List<Course> getCourses() {
        return List.copyOf(courses);
    }

    public void addTeacher(Teacher teacher) {
        if (teacher != null && !teachers.contains(teacher))
            teachers.add(teacher);
    }

    public void addCourse(Course course) {
        if (course != null && !courses.contains(course))
            courses.add(course);
    }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Название кафедры обязательно");
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
