package Model;

public enum Gadgets {
    Skyffel(1),
    Korp_Lvl1(2),
    Korp_Lvl2(3);

    private int value;
    Gadgets(int value) {
        this.value = value;
    }
    public int getValue() {
        return value;
    }

}
