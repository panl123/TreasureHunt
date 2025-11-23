/**
 * Represents a guardian enemy that protects treasure chests.
 * Each guardian has a name and strength value.
 * 
 * @author Pan Hongbo
 * @version 1.0, Nov 2025
 */
public class Guardian {
    private String name;
    private int strength;

    public Guardian(String name, int strength) {
        this.name = name;
        this.strength = strength;
    }

    public String getName() {
        return name;
    }

    public int getStrength() {
        return strength;
    }

    /**
     * Fight the guardian using the player's attack power.
     * Prints appropriate status messages and returns true if the player wins.
     * 
     * @param player the player fighting the guardian
     * @return true if player defeats guardian, false otherwise
     */
    public boolean fight(Player player) {
        System.out.println("A " + name + " blocks your way!");

        if (player.getAttack() >= strength) {
            System.out.println("You defeated the " + name + "!");
            return true;
        } else {
            int damage = strength - player.getAttack();
            player.takeDamage(damage);
            System.out.println("The " + name + " (" + strength + " strength) was too strong. You lost " + damage + " HP!");
            return false;
        }
    }
}
