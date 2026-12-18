package Model;

public class Player {
    private String name;
    private int points;
    private Tool[] inventory;
    private Tool selectedTool;

    public Player(String name) {
        this.name = name;
        points = 0;
        inventory = new Tool[3];
        inventory[0] = new Shovel();
        inventory[1] = null;
        inventory[2] = null;
        selectedTool = inventory[0];
    }

    public String getName() {
        return name;
    }
    public int getPoints() {
        return points;
    }

    public void addPoints(int value) {
        if (value > 0){
            points += value;
        }
    }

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

    public Tool getSelectedTool() {
        return selectedTool;
    }

    public boolean selectTool(Gadgets gadget){
        Tool tool = getTool(gadget);
        if (tool != null){
            selectedTool = tool;
            return true;
        }
        return false;
    }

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
