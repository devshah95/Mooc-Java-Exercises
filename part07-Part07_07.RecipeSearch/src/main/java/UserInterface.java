import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.Paths;

public class UserInterface {
    private ArrayList<Recipe> items;
    private Scanner scanner;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
        this.items = new ArrayList<>();
    }

    public void start() {
        System.out.print("File to read: ");
        String fileName = scanner.nextLine();

        try (Scanner scanner = new Scanner(Paths.get(fileName))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                if (!line.isEmpty()) {
                    String name = line;
                    int cookTime = Integer.valueOf(scanner.nextLine());
                    ArrayList<String> currentIngrediants = new ArrayList<>();
                    while (scanner.hasNextLine()) {
                        String ingrediant = scanner.nextLine();

                        if (ingrediant.isEmpty()) {
                            break;
                        }
                        currentIngrediants.add(ingrediant);
                    }
                    items.add(new Recipe(name, cookTime, currentIngrediants));
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        while (true) {
            System.out.println("Commands:");
            System.out.println("list - lists the recipes");
            System.out.println("stop - stops the program");
            System.out.println("find name - searches recipes by name");
            System.out.println("find cooking time - searches recipes by cooking time");
            System.out.println("find ingredient - searches recipes by ingredient");
            System.out.println("");
            System.out.print("Enter command: ");
            String command = scanner.nextLine();

            if (command.equals("stop")) {
                break;
            }
            if (command.equals("list")) {
                System.out.println("");
                System.out.println("Recipes:");
                for (Recipe item : items) {
                    System.out.println(item);
                }
                System.out.println("");
            }
            if (command.equals("find name")) {
                System.out.print("Searched word: ");
                String word = scanner.nextLine();
                System.out.println("");
                System.out.println("Recipes:");
                for (Recipe item : items) {
                    if (item.getName().contains(word)) {
                        System.out.println(item);
                    }
                }
                System.out.println("");
            }
            if (command.equals("find cooking time")) {
                System.out.print("Max cooking time: ");
                int time = Integer.valueOf(scanner.nextLine());
                System.out.println("");
                System.out.println("Recipes:");

                for (Recipe item : items) {
                    if (item.getCookTime() <= time) {
                        System.out.println(item);
                    }
                }
                System.out.println("");
            }
            if (command.equals("find ingredient")) {
                System.out.print("Ingredient: ");
                String singleItem = scanner.nextLine();

                System.out.println("");
                System.out.println("Recipes:");
                for (Recipe item : items) {
                    for (String ingrediant : item.getIngrediants()) {
                        if (ingrediant.contains(singleItem)) {
                            System.out.println(item);
                            break;
                        }
                    }
                }
                System.out.println("");
            }
        }
    }
}