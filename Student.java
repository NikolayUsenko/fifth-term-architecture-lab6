public class Student extends Person {
    private Group group;

    public Student(String id, String fullName, Group group) {
        super(id, fullName);
        this.group = group;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    @Override
    public String toString() {
        return getFullName() + " [" + getId() + ", " + (group == null ? "без группы" : group.getName()) + "]";
    }
}
