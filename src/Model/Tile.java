package Model;

public class Tile {
    private int durability;
    private final Rasmassor material;
    private final Skatter treasure;
    private final Gadgets gadget;

    public Tile(Rasmassor material, Skatter treasure) {
        this.material = material;
        this.treasure = treasure;
        this.durability = material.getDurability();
        this.gadget = null;
    }

    public Tile(Rasmassor material, Gadgets gadget) {
        this.material = material;
        this.treasure = null;
        this.durability = material.getDurability();
        this.gadget = gadget;
    }

    public Rasmassor getMaterial() {
        return material;
    }

    public int getDurability() {
        return durability;
    }

    public Skatter getTreasure() {
        return treasure;
    }

    public Gadgets getGadget() {
        return gadget;
    }

    public boolean hasTreasure() {
        return treasure != null;
    }

    public boolean hasGadget() {
        return gadget != null;
    }

    public boolean isBroken() {
        return durability == 0;
    }

    public void takeDamage(int damage) {
        if (damage > 0 && !isBroken()) {
            durability -= damage;
            if (durability < 0) {
                durability = 0;
            }
        }
    }
}
