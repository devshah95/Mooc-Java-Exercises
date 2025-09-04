import java.util.ArrayList;

public class Grades {
    private ArrayList<Integer> grades;
    private ArrayList<Integer> passingGrades;
    private ArrayList<Integer> distribution;

    public Grades() {
        this.grades = new ArrayList<>();
        this.passingGrades = new ArrayList<>();
        this.distribution = new ArrayList<>();
    }

    public void add(int grade) {
        if (grade <= 100 && grade >= 0)
            this.grades.add(grade);
        if (grade >= 50 && grade <= 100) {
            this.passingGrades.add(grade);
        }
        if (grade >= 0 && grade <= 49) {
            this.distribution.add(0);
        }

        if (grade >= 50 && grade <= 59) {
            this.distribution.add(1);
        }

        if (grade >= 60 && grade <= 69) {
            this.distribution.add(2);
        }

        if (grade >= 70 && grade <= 79) {
            this.distribution.add(3);
        }

        if (grade >= 80 && grade <= 89) {
            this.distribution.add(4);
        }

        if (grade >= 90 && grade <= 100) {
            this.distribution.add(5);
        }
    }

    public int sum(ArrayList<Integer> list) {
        int sum = 0;
        for (int grade : list) {
            sum += grade;
        }
        return sum;
    }

    public double average() {
        return ((double) sum(this.grades) / this.grades.size());
    }

    public void printAverage() {
        if (this.grades.size() > 0) {
            System.out.println("Point average (all): " + average());
        }
    }

    public double passingGradeAverage() {
        if (this.passingGrades.isEmpty()) {
            return 0;
        }
        return (double) sum(this.passingGrades) / this.passingGrades.size();
    }

    public void printPassingGradeAverage() {
        if (this.passingGrades.isEmpty()) {
            System.out.println("Point average (passing): -");
        } else {
            System.out.println("Point average (passing): " + passingGradeAverage());
        }
    }

    public double passPercent() {
        return 100.0 * this.passingGrades.size() / this.grades.size();
    }

    public void printPassingPercent() {
        if (this.passingGrades.isEmpty()) {
            System.out.println("Pass percentage: 0.0");
        } else {
            System.out.println("Pass percentage: " + passPercent());
        }
    }

    public int getGrade(int query) {
        int count = 0;
        for (int grade : distribution) {
            if (grade == query) {
                count++;
            }
        }
        return count;
    }

    public void stars(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print("*");
        }
    }

    public void printGradeDistribution() {
        for (int i = 5; i >= 0; i--) {

            System.out.print(i + ": ");
            stars(getGrade(i));
            System.out.println("");
        }
    }
}
