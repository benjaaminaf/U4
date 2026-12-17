package Model;

public enum Skatter {
    Koppar(1500),
    Silver(30000),
    Guld(40000),
    Platinum(50000),
    Smaragd(1500000),
    Diamant(300000),
    Elskrot(5);

    private int value;
    private Skatter(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
