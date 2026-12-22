package Model;

/**
 * Represents a shovel that can break all materials except iron.
 * Extends the Tool class and increases its damage based on
 * the current upgrade level.
 *
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 */
public class Shovel extends Tool {

    /**
     * Calculates the damage dealt by the shovel based on
     * its base damage and current upgrade level.
     *
     * @return the base damage of one plus the current upgrade level
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */@Override
    public int getDamage(){
        return 1 + getUpgradeLevel();
    }

    /**
     * Determines whether the shovel can break the specified material.
     *
     * @param material the material to be broken
     * @return false if the material is iron, otherwise true
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    @Override
    public boolean canBreak(Rasmassor material){
        return material != Rasmassor.Järn;
    }
}
