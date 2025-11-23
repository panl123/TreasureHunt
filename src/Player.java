/**
 * Represents the player in the Treasure Hunt game.
 * Manages stats (HP, attack, gold) and inventory (BST of treasures).
 * 
 * @author Your Name
 * @version 1.0, Nov 2025
 */
public class Player {
    private int hp;
    private int attack;
    private int gold;
    private BinarySearchTreeADT<String, Treasure> inventory;

    public Player() {
        this.hp = 100;
        this.attack = 10;
        this.gold = 0;
        this.inventory = new LinkedBinarySearchTree<>();
    }

    public int getHP() { return hp; }
    public int getAttack() { return attack; }
    public int getGold() { return gold; }

    public void collectTreasure(Treasure t) {
        inventory.insert(t.getName(), t);
        t.applyEffect(this);
    }

    public void listInventory() {
        for (Treasure t : inventory) {
            System.out.println("- " + t);
        }
    }

    public void sellTreasure(String name) {
        Treasure t = inventory.find(name);
        if (t != null) {
            inventory.remove(name);
            t.removeEffect(this);
            addGold(t.getValue());
            System.out.println("Sold " + name + " for " + t.getValue() + " gold.");
        } else {
            System.out.println("No treasure named " + name + " found in inventory.");
        }
    }

    public void heal(int amount) {
        hp += amount;
    }

    public void takeDamage(int amount) {
        hp -= amount;
        if (hp < 0) hp = 0;
    }

    public void increaseAttack(int bonus) {
        attack += bonus;
    }

    public void decreaseAttack(int amount) {
        attack -= amount;
        if (attack < 0) attack = 0; // 保证不为负
    }

    public void addGold(int amount) {
        gold += amount;
    }

    public void printStats() {
        System.out.println("HP: " + hp + " | Attack: " + attack + " | Gold: " + gold);
    }
}
