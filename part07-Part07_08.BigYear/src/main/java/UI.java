import java.util.ArrayList;
import java.util.Scanner;

public class UI {
    private Database database;
    private Scanner scanner;

    public UI(Scanner scanner) {
        this.scanner = scanner;
        this.database = new Database();
    }

    public void start() {
        while (true) {
            System.out.print("?");
            String input = scanner.nextLine();

            if (input.equals("Add")) {
                System.out.print("Name: ");
                String addName = scanner.nextLine();
                System.out.print("Name in Latin: ");
                String addLatinName = scanner.nextLine();
                Bird singleBird = new Bird(addName, addLatinName);

                database.add(singleBird);
            }
            if (input.equals("Observation")) {
                System.out.print("Bird? ");
                String birdName = scanner.nextLine();

                if (!database.findBird(birdName)) {
                    System.out.println("Not a bird!");
                }
            }
            if (input.equals("All")) {
                database.printAll();
            }
            if (input.equals("One")) {
                System.out.print("Bird? ");
                String birdName = scanner.nextLine();
                if (!database.printOne(birdName)) {
                    System.out.println("No birds in database!");
                }
            }
            if (input.equals("Quit")) {
                break;
            }
        }
    }
}
