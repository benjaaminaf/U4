package Model;

public enum Rasmassor {
    Lera(1),
    Trä(2),
    Sten(3),
    Järn(4);

    private final int durability;

    Rasmassor(int durability) {
        this.durability = durability;
    }
    public int getDurability() {
        return durability;
    }

}
