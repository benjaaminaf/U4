package Model;

public enum Gadgets {
    Skyffel(1),
    Korp(1),
    Tryckluftsborr(3);

    private int value;
    Gadgets(int value) {
        this.value = value;
    }
    public int getValue() {
        return value;
    }

}
