package Model;

public enum Rasmassor {
    Lera(1),
    Trä(2),
    Sten(3),
    Järn(4);


    private final int value;
    Rasmassor(int value) {
        this.value = value;
    }
    public int getValue() {
        return value;
    }

}
