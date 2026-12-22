package Model;

/**
 * Represents a player in the game.
 * Manages the player's name, points, tool inventory
 * and currently selected tool.
 * Responsible for unlocking, upgrading and selecting tools.
 *
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 */
public class Player {
    private String name;
    private int points;
    private Tool[] inventory;
    private Tool selectedTool;

    /**
     * Creates a new player with the specified name and zero points.
     * Initializes an inventory with three tool slots and sets
     * the shovel as the initially selected tool.
     *
     * @param name the name of the player
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Player(String name) {
        this.name = name;
        points = 0;
        inventory = new Tool[3];
        inventory[0] = new Shovel();
        inventory[1] = null;
        inventory[2] = null;
        selectedTool = inventory[0];
    }

    /**
     * Retrieves the name of the player.
     *
     * @return the player's name
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the player's current score.
     *
     * @return the total number of points earned by the player
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getPoints() {
        return points;
    }

    /**
     * Adds the specified number of points to the player's score.
     * Ignores values that are less than or equal to zero.
     *
     * @param value the number of points to add
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void addPoints(int value) {
        if (value > 0){
            points += value;
        }
    }

    /**
     * Retrieves the tool corresponding to the specified gadget
     * from the player's inventory.
     *
     * @param gadget the type of tool to retrieve
     * @return the corresponding tool, or null if the tool has not
     *         been unlocked or the gadget is not a tool
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Tool getTool(Gadgets gadget){
        switch (gadget){

            case Skyffel:
                return inventory[0];

            case Korp:
                return inventory[1];

            case Tryckluftsborr:
                return inventory[2];

            default:
                return null;
        }

    }

    /**
     * Retrieves the tool currently selected by the player.
     *
     * @return the currently selected tool
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Tool getSelectedTool() {
        return selectedTool;
    }

    /**
     * Attempts to select the specified tool from the player's inventory.
     * Keeps the currently selected tool if the requested tool
     * is unavailable.
     *
     * @param gadget the type of tool to select
     * @return true if the tool was successfully selected, otherwise false
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public boolean selectTool(Gadgets gadget){
        Tool tool = getTool(gadget);
        if (tool != null){
            selectedTool = tool;
            return true;
        }
        return false;
    }

    /**
     * Unlocks a pickaxe or jackhammer if the player does not
     * already own the specified tool.
     * Upgrades the tool if it is already in the player's inventory.
     * Ignores all other gadgets.
     *
     * @param gadget the type of tool to unlock or upgrade
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void unlockOrUpgradeTool(Gadgets gadget){
        switch (gadget){

            case Korp:
                if (inventory[1] == null){
                    inventory[1] = new Pickaxe();
                } else {
                    inventory[1].upgrade();
                }
                break;

            case Tryckluftsborr:
                if (inventory[2] == null){
                    inventory[2] = new Jackhammer();
                } else  {
                    inventory[2].upgrade();
                }
                break;

            default:
                break;
        }
    }
}
