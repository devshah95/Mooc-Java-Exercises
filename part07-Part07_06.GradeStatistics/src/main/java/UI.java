import java.util.Scanner;

public class UI {
    private Scanner scanner;
    private Grades grades;

    public UI(Scanner scanner) {
        this.scanner = scanner;
        this.grades = new Grades();
    }

    public void start() {
        System.out.println("Enter point totals, -1 stops:");

        while (true) {
            int input = Integer.valueOf(scanner.nextLine());
            if (input == -1) {
                grades.printAverage();
                grades.printPassingGradeAverage();
                grades.printPassingPercent();
                grades.printGradeDistribution();
                break;
            } else {
                this.grades.add(input);
            }
        }
    }
}
