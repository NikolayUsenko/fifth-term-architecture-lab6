import java.util.ArrayList;
import java.util.List;

public class Group {
    private final String id;
    private String name;
    private int studyYear;
    private final List<Student> students = new ArrayList<>();

    public Group(String id, String name, int studyYear) {
        if (id == null || id.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("ID и название группы обязательны");
        if (studyYear < 1 || studyYear > 6)
            throw new IllegalArgumentException("Курс обучения должен быть от 1 до 6");
        this.id = id;
        this.name = name;
        this.studyYear = studyYear;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getStudyYear() {
        return studyYear;
    }

    public List<Student> getStudents() {
        return List.copyOf(students);
    }

    public void addStudent(Student student) {
        if (student != null && !students.contains(student)) {
            students.add(student);
            if (student.getGroup() != this)
                student.setGroup(this);
        }
    }

    public void removeStudent(Student student) {
        if (students.remove(student) && student.getGroup() == this)
            student.setGroup(null);
    }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Название группы обязательно");
        this.name = name;
    }

    public void setStudyYear(int year) {
        if (year < 1 || year > 6)
            throw new IllegalArgumentException("Курс обучения должен быть от 1 до 6");
        this.studyYear = year;
    }

    @Override
    public String toString() {
        return name + " (курс " + studyYear + ")";
    }
}
