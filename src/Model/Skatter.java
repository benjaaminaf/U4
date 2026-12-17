package Model;

public enum Skatter {
    Koppar(1000),
    Silver(2500),
    Guld(5000),
    Platinum(10000),
    Smaragd(15000),
    Diamant(20000),
    Elskrot(255);

    private final int value;
    private Skatter(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
