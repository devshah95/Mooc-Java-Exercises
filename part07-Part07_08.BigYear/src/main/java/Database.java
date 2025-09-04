import java.util.ArrayList;

public class Database {
    private ArrayList<Bird> birdList;

    public Database() {
        this.birdList = new ArrayList<>();
    }

    public void add(Bird bird) {
        this.birdList.add(bird);
    }

    public Boolean findBird(String name) {
        for (Bird bird : birdList) {
            if (bird.getName().equals(name) || bird.getLatinName().equals(name)) {
                bird.observe();
                return true;
            }
        }
        return false;
    }

    public void printAll() {
        for (Bird bird : birdList) {
            System.out.println(bird);
        }
    }

    public boolean printOne(String name) {
        for (Bird bird : birdList) {
            if (bird.getName().equals(name) || bird.getLatinName().equals(name)) {
                System.out.println(bird);
                return true;
            }
        }
        return false;
    }
}
