import java.util.ArrayList;

public class Recipe {
    private String name;
    private int cookTime;
    private ArrayList<String> ingrediants;

    public Recipe(String name, int cookTime, ArrayList<String> ingrediants) {
        this.name = name;
        this.cookTime = cookTime;
        this.ingrediants = ingrediants;
    }

    public String toString() {
        return this.name + ", " + "cooking time: " + this.cookTime;
    }

    public String getName() {
        return this.name;
    }

    public int getCookTime() {
        return this.cookTime;
    }

    public ArrayList<String> getIngrediants() {
        return ingrediants;
    }
}
