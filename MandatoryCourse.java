public class MandatoryCourse extends Course {
    public MandatoryCourse(String id, String name, Teacher teacher, int credits) {
        super(id, name, teacher, credits);
    }

    @Override
    public String getCourseType() {
        return "обязательный";
    }
}
