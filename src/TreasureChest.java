import java.util.ArrayList;
import java.util.List;

/**
 * Represents a treasure chest that can hold multiple treasures.
 * Internally uses an ArrayList to store treasures.
 * 
 * @author Your Name
 * @version 1.0, Nov 2025
 */
public class TreasureChest {
    private ArrayList<Treasure> treasures;

    public TreasureChest() {
        treasures = new ArrayList<>();
    }

    /**
     * Returns the list of treasures in the chest.
     * @return a List of treasures
     */
    public List<Treasure> getTreasures() {
        return treasures;
    }

    /**
     * Adds a treasure to the chest.
     * @param treasure the treasure to add
     */
    public void addTreasure(Treasure treasure) {
        treasures.add(treasure);
    }

    /**
     * Checks if the chest is empty.
     * @return true if no treasures, false otherwise
     */
    public boolean isEmpty() {
        return treasures.isEmpty();
    }
}
