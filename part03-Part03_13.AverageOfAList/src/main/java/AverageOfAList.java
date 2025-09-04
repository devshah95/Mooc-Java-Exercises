
import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfAList {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        while (true) {
            int num = Integer.valueOf(scanner.nextLine());
            if (num == -1) {
                break;
            }
            numbers.add(num);
        }
        double sum = 0;
        for (int item : numbers) {
            sum += item;
        }
        System.out.println("Average: " + sum / numbers.size());
    }
}
