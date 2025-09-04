
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int counter = 0;
        int nameLength = 0;
        String name = "";

        while (true) {
            String data = scanner.nextLine();

            if (data.equals("")) {
                break;

            }
            String[] info = data.split(",");
            counter++;
            sum += Integer.valueOf(info[1]);

            if (info[0].length() > nameLength) {
                nameLength = info[0].length();
                name = info[0];
            }
        }
        System.out.println("Longest name: " + name);
        System.out.println("Average of the birth years: " + (double) sum / counter);
    }
}
