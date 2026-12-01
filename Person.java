public abstract class Person {
    private final String id;
    private String fullName;

    protected Person(String id, String fullName) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("ID не может быть пустым");
        if (fullName == null || fullName.isBlank())
            throw new IllegalArgumentException("ФИО не может быть пустым");
        this.id = id;
        this.fullName = fullName;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank())
            throw new IllegalArgumentException("ФИО не может быть пустым");
        this.fullName = fullName;
    }
}
