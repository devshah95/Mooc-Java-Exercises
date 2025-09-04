import java.util.ArrayList;

public class Hold {

    private int maxWeight;
    private ArrayList<Suitcase> suitcasesInHold;

    public Hold(int maxWeight) {
        this.maxWeight = maxWeight;
        suitcasesInHold = new ArrayList<>();
    }

    public void addSuitcase(Suitcase suitcase) {
        if (getWeight() + suitcase.getWeight() <= this.maxWeight) {
            suitcasesInHold.add(suitcase);
        }
    }

    public int getWeight() {
        int weight = 0;
        for (Suitcase suitcase : suitcasesInHold) {
            weight += suitcase.getWeight();
        }
        return weight;
    }

    public String toString() {
        return suitcasesInHold.size() + " suitcases (" + getWeight() + " kg)";
    }

    public void printItems() {
        for (Suitcase suitcase : suitcasesInHold) {
            suitcase.printItems();
        }
    }
}
