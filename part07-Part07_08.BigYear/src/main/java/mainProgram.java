
import java.util.Scanner;

public class mainProgram {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        UI userInterface = new UI(scan);
        userInterface.start();
    }

}
