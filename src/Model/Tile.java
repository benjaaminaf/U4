package Model;

/**
 * Represents a single tile on the game board.
 * Each tile consists of a material with a specific durability
 * and can contain either a treasure or a gadget.
 * Responsible for tracking damage and determining whether
 * the tile has been broken.
 *
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 */
public class Tile {
    private int durability;
    private final Rasmassor material;
    private final Skatter treasure;
    private final Gadgets gadget;

    /**
     * Creates a tile containing a treasure and initializes
     * its durability based on the specified material.
     *
     * @param material the material of the tile
     * @param treasure the treasure hidden inside the tile
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Tile(Rasmassor material, Skatter treasure) {
        this.material = material;
        this.treasure = treasure;
        this.durability = material.getDurability();
        this.gadget = null;
    }

    /**
     * Creates a tile containing a gadget and initializes
     * its durability based on the specified material.
     *
     * @param material the material of the tile
     * @param gadget the gadget hidden inside the tile
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Tile(Rasmassor material, Gadgets gadget) {
        this.material = material;
        this.treasure = null;
        this.durability = material.getDurability();
        this.gadget = gadget;
    }

    /**
     * Retrieves the material of the tile.
     *
     * @return the material of the tile
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Rasmassor getMaterial() {
        return material;
    }

    /**
     * Retrieves the remaining durability of the tile.
     *
     * @return the current durability of the tile
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getDurability() {
        return durability;
    }

    /**
     * Retrieves the treasure hidden inside the tile.
     *
     * @return the treasure, or null if the tile contains no treasure
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Skatter getTreasure() {
        return treasure;
    }

    /**
     * Retrieves the gadget hidden inside the tile.
     *
     * @return the gadget, or null if the tile contains no gadget
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Gadgets getGadget() {
        return gadget;
    }

    /**
     * Checks whether the tile contains a treasure.
     *
     * @return true if the tile contains a treasure, otherwise false
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public boolean hasTreasure() {
        return treasure != null;
    }

    /**
     * Checks whether the tile contains a gadget.
     *
     * @return true if the tile contains a gadget, otherwise false
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public boolean hasGadget() {
        return gadget != null;
    }

    /**
     * Checks whether the tile has been broken by determining
     * if its remaining durability is zero.
     *
     * @return true if the tile is broken, otherwise false
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public boolean isBroken() {
        return durability == 0;
    }

    /**
     * Reduces the tile's durability by the specified amount of damage.
     * Ignores non-positive damage and damage to already broken tiles.
     * Ensures that the durability never falls below zero.
     *
     * @param damage the amount of damage to apply to the tile
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void takeDamage(int damage) {
        if (damage > 0 && !isBroken()) {
            durability -= damage;
            if (durability < 0) {
                durability = 0;
            }
        }
    }
}
