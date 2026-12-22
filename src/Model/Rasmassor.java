package Model;

/**
 * Represents the different types of materials found on the game board.
 * Each material has a predefined durability that determines
 * how much damage is required to break a tile.
 *
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 */
public enum Rasmassor {
    Lera(1),
    Trä(2),
    Sten(3),
    Järn(4);

    /**
     * Initializes a material with the specified durability.
     *
     * @param durability the amount of damage required to break the material
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    private final int durability;

    /**
     * Retrieves the predefined durability of the material.
     *
     * @return the durability of the material
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    Rasmassor(int durability) {
        this.durability = durability;
    }

    /**
     * Retrieves the predefined durability of the material.
     *
     * @return the durability of the material
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getDurability() {
        return durability;
    }
}
