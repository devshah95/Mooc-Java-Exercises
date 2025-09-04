import java.util.Scanner;

public class UserInterface {

    private JokeManager manager;
    private Scanner scanner;

    public UserInterface(JokeManager manager, Scanner scanner) {
        this.manager = manager;
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("command: ");
        String num = scanner.nextLine();
        while (true) {
            if (num.equals("1")) {
                System.out.println("Add a joke");
                String joke = scanner.nextLine();
                manager.addJoke(joke);
            } else if (num.equals("2")) {
                System.out.println(manager.drawJoke());
            } else if (num.equals("3")) {
                manager.printJokes();
            } else if (num.equals("X")) {
                break;
            }
        }
    }
}
