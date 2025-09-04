
import java.util.ArrayList;
import java.util.Scanner;

public class GreatestInList {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();
        while (true) {
            int input = Integer.valueOf(scanner.nextLine());
            if (input == -1) {
                break;
            }

            list.add(input);
        }

        System.out.println("");

        int highest = list.get(0);

        for (Integer i : list) {
            if (i > highest) {
                highest = i;
            }
        }
        System.out.println("The greatest number: " + highest);

    }
}
