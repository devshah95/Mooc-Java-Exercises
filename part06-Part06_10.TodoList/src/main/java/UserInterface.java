import java.util.Scanner;

public class UserInterface {

    private TodoList list;
    private Scanner scanner;

    public UserInterface(TodoList list, Scanner scanner) {
        this.list = list;
        this.scanner = scanner;
    }

    public void start() {
        while (true) {
            System.out.print("Command: ");
            String input = scanner.nextLine();
            if (input.equals("stop")) {
                break;
            } else if (input.equals("add")) {
                System.out.print("To add: ");
                String task = scanner.nextLine();
                list.add(task);
            } else if (input.equals("list")) {
                list.print();
            } else if (input.equals("remove")) {
                System.out.print("Which one is removed: ");
                int task = Integer.valueOf(scanner.nextLine());
                list.remove(task);
            }
        }
    }
}
