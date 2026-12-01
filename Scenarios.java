import java.time.LocalDate;

/** Демонстрация трёх сценариев, включая альтернативные ветки (исключения). */
public class Scenarios {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("T1", "Иванов Иван Иванович", "доцент");
        Teacher other = new Teacher("T2", "Смирнов Пётр Сергеевич", "профессор");
        Group group = new Group("G1", "ПИ-21", 3);
        Student anna = new Student("S1", "Петрова Анна", group);
        Student max = new Student("S2", "Сидоров Максим", group);
        Course oop = new MandatoryCourse("C1", "ООП", teacher, 4);
        Course ml = new ElectiveCourse("C2", "Машинное обучение", teacher, 3, "ИИ");

        StudentRepository students = new InMemoryStudentRepository();
        CourseRepository courses = new InMemoryCourseRepository();
        GradeRepository grades = new InMemoryGradeRepository();
        students.save(anna);
        students.save(max);
        courses.save(oop);
        courses.save(ml);

        EnrollmentService enrollment = new EnrollmentService(students, courses);
        GradeService gradeService = new GradeService(students, courses, grades);
        GpaService gpaService = new GpaService(students, grades, new GpaCalculator());

        System.out.println("=== Сценарий 1: запись на курс ===");
        enrollment.enroll("S1", "C1");
        enrollment.enroll("S1", "C2");
        System.out.println("Записаны на C1: " + oop.getStudents());
        run("повторная запись", () -> enrollment.enroll("S1", "C1"));
        run("студент не найден", () -> enrollment.enroll("S99", "C1"));
        run("курс не найден", () -> enrollment.enroll("S1", "C99"));

        System.out.println("\n=== Сценарий 2: выставление оценки ===");
        System.out.println(gradeService.addGrade("T1", "S1", "C1", 5, LocalDate.now()));
        System.out.println(gradeService.addGrade("T1", "S1", "C2", 4, LocalDate.now()));
        run("студент не найден", () -> gradeService.addGrade("T1", "S99", "C1", 5, null));
        run("курс не найден", () -> gradeService.addGrade("T1", "S1", "C99", 5, null));
        run("чужой преподаватель", () -> gradeService.addGrade(other.getId(), "S1", "C1", 5, null));
        run("не записан на курс", () -> gradeService.addGrade("T1", "S2", "C1", 5, null));
        run("оценка уже есть", () -> gradeService.addGrade("T1", "S1", "C1", 4, null));
        enrollment.enroll("S2", "C1");
        run("неверное значение", () -> gradeService.addGrade("T1", "S2", "C1", 7, null));

        System.out.println("\n=== Сценарий 3: расчёт GPA ===");
        System.out.printf("GPA Анны: %.2f%n", gpaService.calculateGpa("S1"));
        System.out.printf("GPA Максима (оценок нет): %.2f%n", gpaService.calculateGpa("S2"));
        run("студент не найден", () -> gpaService.calculateGpa("S99"));
    }

    private static void run(String title, Runnable action) {
        try {
            action.run();
            System.out.println("[" + title + "] ошибки не было (неожиданно)");
        } catch (EducationalSystemException e) {
            System.out.println("[" + title + "] " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
