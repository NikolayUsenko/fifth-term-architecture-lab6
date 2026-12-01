public class EnrollmentService {
    private final StudentRepository students;
    private final CourseRepository courses;

    public EnrollmentService(StudentRepository students, CourseRepository courses) {
        this.students = students;
        this.courses = courses;
    }

    public void enroll(String studentId, String courseId) {
        Student student = students.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Студент не найден: " + studentId));
        Course course = courses.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException("Курс не найден: " + courseId));
        if (course.isEnrolled(student))
            throw new DuplicateEntityException("Студент уже записан на курс: " + courseId);
        course.enroll(student);
    }
}
