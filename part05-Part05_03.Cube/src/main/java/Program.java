
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Cube item = new Cube(4);
        System.out.println(item.volume());
        System.out.println(item);
    }
}
