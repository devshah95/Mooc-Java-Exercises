import java.util.ArrayList;

public class Suitcase {

    private int maxWeight;
    private ArrayList<Item> itemsInSuitcase;

    public Suitcase(int maxWeight) {
        this.maxWeight = maxWeight;
        this.itemsInSuitcase = new ArrayList<>();
    }

    public void addItem(Item item) {
        if (item.getWeight() + getWeight() <= this.maxWeight) {
            this.itemsInSuitcase.add(item);
        }
    }

    public int getWeight() {
        int weight = 0;

        for (Item item : itemsInSuitcase) {
            weight += item.getWeight();
        }
        return weight;
    }

    public String toString() {
        if (itemsInSuitcase.size() != 1 && itemsInSuitcase.size() != 0) {
            return itemsInSuitcase.size() + " items (" + getWeight() + " kg)";
        }
        if (itemsInSuitcase.size() == 1) {
            return itemsInSuitcase.size() + " item (" + getWeight() + " kg)";
        }
        return "no items (0 kg)";
    }

    public void printItems() {
        for (Item item : itemsInSuitcase) {
            System.out.println(item);
        }
    }

    public int totalWeight() {
        return getWeight();
    }

    public Item heaviestItem() {
        if (itemsInSuitcase.isEmpty()) {
            return null;
        }
        Item heaviest = itemsInSuitcase.get(0);
        for (Item item : itemsInSuitcase) {
            if (heaviest.getWeight() < item.getWeight()) {
                heaviest = item;
            }
        }
        return heaviest;
    }
}
