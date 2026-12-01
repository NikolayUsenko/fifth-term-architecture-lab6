public abstract class Course {
    private final String id;
    private String name;
    private Teacher teacher;
    private int credits;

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

    public abstract String getCourseType();

    @Override
    public String toString() {
        return name + " (" + getCourseType() + ", " + credits + " кр.)";
    }
}
