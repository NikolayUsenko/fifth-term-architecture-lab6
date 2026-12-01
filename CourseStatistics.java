public class CourseStatistics {
    private final Course course;
    private final double averageGrade;
    private final int gradeCount;

    public CourseStatistics(Course course, double averageGrade, int gradeCount) {
        this.course = course;
        this.averageGrade = averageGrade;
        this.gradeCount = gradeCount;
    }

    public Course getCourse() {
        return course;
    }

    public double getAverageGrade() {
        return averageGrade;
    }

    public int getGradeCount() {
        return gradeCount;
    }

    @Override
    public String toString() {
        return course.getName() + ": средняя оценка=" + String.format("%.2f", averageGrade) + ", оценок=" + gradeCount;
    }
}
