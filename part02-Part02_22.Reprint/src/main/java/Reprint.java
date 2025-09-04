
import java.util.Scanner;

public class Reprint {

    public static void main(String[] args) {

        System.out.println("How many times?");
        Scanner scanner = new Scanner(System.in);
        int times = Integer.valueOf(scanner.nextLine());

        while (times > 0) {
            printText();
            times -= 1;
        }
    }

    public static void printText() {
        System.out.println("In a hole in the ground there lived a method");
    }
}
