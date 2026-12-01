import java.time.LocalDate;

public class Program {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("T1", "Иванов Иван Иванович", "доцент");
        Department department = new Department("D1", "Кафедра информатики");
        department.addTeacher(teacher);
        Group group = new Group("G1", "ПИ-21", 3);
        Student student = new Student("S1", "Петрова Анна", group);
        group.addStudent(student);
        GraduateStudent graduate = new GraduateStudent("S2", "Сидоров Максим", group, "Методы машинного обучения");
        group.addStudent(graduate);
        Course mandatory = new MandatoryCourse("C1", "Объектно-ориентированное программирование", teacher, 4);
        Course elective = new ElectiveCourse("C2", "Введение в машинное обучение", teacher, 3,
                "Искусственный интеллект");
        department.addCourse(mandatory);
        department.addCourse(elective);
        StudentRepository students = new InMemoryStudentRepository();
        CourseRepository courses = new InMemoryCourseRepository();
        GradeRepository grades = new InMemoryGradeRepository();
        students.save(student);
        students.save(graduate);
        courses.save(mandatory);
        courses.save(elective);
        GradeService service = new GradeService(students, courses, grades);
        EnrollmentService enrollment = new EnrollmentService(students, courses);
        enrollment.enroll("S1", "C1");
        enrollment.enroll("S1", "C2");
        enrollment.enroll("S2", "C1");
        service.addGrade("T1", "S1", "C1", 5, LocalDate.now());
        service.addGrade("T1", "S1", "C2", 4, LocalDate.now());
        service.addGrade("T1", "S2", "C1", 4, LocalDate.now());
        System.out.println("Кафедра: " + department);
        System.out.println("Преподаватели: " + department.getTeachers());
        System.out.println("Курсы: " + department.getCourses());
        System.out.println("Группа: " + group + "; студенты: " + group.getStudents());
        System.out.println("Оценки: " + grades.findAll());
        System.out.printf("Средний балл Анны: %.2f%n",
                new GpaService(students, grades, new GpaCalculator()).calculateGpa("S1"));
        System.out.println(new CourseStatisticsService(courses, grades).getStatistics("C1"));
    }
}
