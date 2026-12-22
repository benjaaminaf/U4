package Model;

/**
 * Represents a pickaxe that can break all types of materials.
 * Extends the Tool class and increases its damage based on
 * the current upgrade level.
 *
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 */
public class Pickaxe extends Tool {

    /**
     * Calculates the damage dealt by the pickaxe based on
     * its base damage and current upgrade level.
     *
     * @return the base damage of one plus the current upgrade level
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    @Override
    public int getDamage(){
        return 1 + getUpgradeLevel();
    }

    /**
     * Determines whether the pickaxe can break the specified material.
     *
     * @param material the material to be broken
     * @return always true since the pickaxe can break all materials
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    @Override
    public boolean canBreak(Rasmassor material){
        return true;
    }
}
