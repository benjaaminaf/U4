package Model;

/**
 * Represents the different types of treasures found on the game board.
 * Each treasure has a predefined value that determines the number
 * of points awarded to the player when collected.
 *
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 */
public enum Skatter {
    Koppar(1000),
    Silver(2500),
    Guld(5000),
    Platinum(10000),
    Smaragd(15000),
    Diamant(20000),
    Elskrot(255);

    /**
     * Represents the different types of treasures found on the game board.
     * Each treasure has a predefined value that determines the number
     * of points awarded to the player when collected.
     *
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    private final int value;

    /**
     * Initializes a treasure with the specified point value.
     *
     * @param value the number of points awarded for collecting the treasure
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    private Skatter(int value) {
        this.value = value;
    }

    /**
     * Retrieves the predefined point value of the treasure.
     *
     * @return the number of points awarded for collecting the treasure
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getValue() {
        return value;
    }
}
