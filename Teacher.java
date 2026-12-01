public class Teacher extends Person {
    private String academicTitle;

    public Teacher(String id, String fullName, String academicTitle) {
        super(id, fullName);
        this.academicTitle = academicTitle == null ? "" : academicTitle;
    }

    public String getAcademicTitle() {
        return academicTitle;
    }

    public void setAcademicTitle(String title) {
        academicTitle = title == null ? "" : title;
    }

    @Override
    public String toString() {
        return getFullName();
    }
}
