
import java.nio.file.Paths;
import java.util.Scanner;

public class RecordsFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Name of the file: ");
        String file = scanner.nextLine();

        try (Scanner printer = new Scanner(Paths.get(file))) {
            while (printer.hasNextLine()) {
                String[] line = printer.nextLine().split(",");
                String name = line[0];
                int age = Integer.valueOf(line[1]);

                System.out.println(name + ", age: " + age + " years");
            }
        } catch (Exception e) {
            System.out.println("Error is " + e.getMessage());
        }
    }
}
