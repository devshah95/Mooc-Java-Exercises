
import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Statistics stats = new Statistics();
        Statistics odd = new Statistics();
        Statistics even = new Statistics();

        System.out.println("Enter numbers: ");
        int input = Integer.valueOf(scanner.nextLine());
        while (input != -1) {
            stats.addNumber(input);

            if (input % 2 == 1) {
                odd.addNumber(input);
            } else {
                even.addNumber(input);
            }
        }
        System.out.println("Sum: " + stats.sum());
        System.out.println("Sum of even numbers: " + even.sum());
        System.out.println("Sum of even numbers: " + odd.sum());
        System.out.println("");
    }
}
