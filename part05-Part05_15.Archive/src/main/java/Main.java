
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Item> items = new ArrayList<>();

        while (true) {
            System.out.println("Identifier? (empty will stop)");
            String input1 = scanner.nextLine();
            if (input1.isEmpty()) {
                break;
            }
            System.out.println("Name? (empty will stop)");
            String input2 = scanner.nextLine();
            if (input2.isEmpty()) {
                break;
            }
            Item newItem = new Item(input1, input2);
            if (!(items.contains(newItem))) {
                items.add(newItem);
            }
        }
        System.out.println("==Items==");
        for (Item item : items) {
            System.out.println(item);
        }
    }
}
