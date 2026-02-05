public class GradeSystem {

    // TASK 1

    public static void executeGradeReport(double score) {

        if (!validateScore(score)) {
            System.out.println("Invalid Score");
            return;
        }

        char grade = calculateLetterGrade(score);

        displayPerformanceMessage(grade);
    }

    public static boolean validateScore(double score) {
        return score >= 0 && score <= 100;
    }

    public static char calculateLetterGrade(double score) {

        if (score >= 80) return 'A';
        else if (score >= 70) return 'B';
        else if (score >= 60) return 'C';
        else if (score >= 50) return 'D';
        else return 'F';
    }

    public static void displayPerformanceMessage(char grade) {
        System.out.println("Your grade is: " + grade);
    }

    // TASK 2 – METHOD OVERLOADING

    public static double calculateClassAverage(double a, double b) {
        return (a + b) / 2;
    }

    public static double calculateClassAverage(double a, double b, double c) {
        return (a + b + c) / 3;
    }

    public static double calculateClassAverage(double[] scores) {

        double sum = 0;

        for (double s : scores) {
            sum += s;
        }

        return sum / scores.length;
    }

    public static void main(String[] args) {

        executeGradeReport(75);

        System.out.println(calculateClassAverage(60, 70));
        System.out.println(calculateClassAverage(60, 70, 80));

        double[] marks = {70, 80, 90};
        System.out.println(calculateClassAverage(marks));
    }
}
