
import java.util.ArrayList;

public class RemoveLast {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();
        names.add("Ana");
        names.add("Bell");
        names.add("Carl");
        names.add("Devarsh");
        removeLast(names);
    }

    public static void removeLast(ArrayList<String> names) {

        if (names.size() == 0) {
            return;
        }
        names.remove(names.size() - 1);
    }
}
