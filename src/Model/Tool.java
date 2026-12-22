package Model;

/**
 * Represents an abstract base class for all digging tools in the game.
 * Manages the upgrade level and defines the methods that subclasses
 * must implement to determine damage and material compatibility.
 *
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 */
public abstract class Tool {
    private int upgradeLevel;

    /**
     * Initializes a tool with an upgrade level of zero.
     *
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Tool(){
        upgradeLevel = 0;
    }

    /**
     * Determines the amount of damage dealt by the tool.
     *
     * @return the amount of damage dealt by the tool
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public abstract int getDamage();

    /**
     * Determines whether the tool can break the specified material.
     *
     * @param material the material to be broken
     * @return true if the tool can break the material, otherwise false
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public abstract boolean canBreak(Rasmassor material);

    /**
     * Increases the tool's upgrade level by one.
     *
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void upgrade(){
        upgradeLevel++;
    }

    /**
     * Retrieves the current upgrade level of the tool.
     *
     * @return the current upgrade level
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getUpgradeLevel(){
        return upgradeLevel;
    }
}