import java.util.List;

public class GpaCalculator {
    public double calculate(List<Grade> grades) {
        if (grades == null || grades.isEmpty())
            return 0.0;
        double sum = 0;
        int credits = 0;
        for (Grade g : grades) {
            int c = g.getCourse().getCredits();
            sum += g.getValue() * c;
            credits += c;
        }
        return credits == 0 ? 0.0 : sum / credits;
    }
}
