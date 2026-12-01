public class ElectiveCourse extends Course {
    private final String subjectArea;

    public ElectiveCourse(String id, String name, Teacher teacher, int credits, String subjectArea) {
        super(id, name, teacher, credits);
        this.subjectArea = subjectArea == null ? "Общее" : subjectArea;
    }

    public String getSubjectArea() {
        return subjectArea;
    }

    @Override
    public String getCourseType() {
        return "элективный: " + subjectArea;
    }
}
