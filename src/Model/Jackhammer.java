package Model;

/**
 * Represents a jackhammer that can break all types of materials.
 * Extends the Tool class and increases its damage based on
 * the current upgrade level.
 *
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 */
public class Jackhammer extends Tool {

    /**
     * Calculates the damage dealt by the jackhammer based on
     * its base damage and current upgrade level.
     *
     * @return the base damage of two plus the current upgrade level
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    @Override
    public int getDamage(){
        return 2 + getUpgradeLevel();
    }

    /**
     * Determines whether the jackhammer can break the specified material.
     *
     * @param material the material to be broken
     * @return always true since the jackhammer can break all materials
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    @Override
    public boolean canBreak(Rasmassor material){
        return true;
    }
}
