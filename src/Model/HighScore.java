package Model;

public class HighScore {

    private final String name;
    private final int points;

    public HighScore(String name, int points){
        this.name = name;
        this.points = points;
    }

    public String getName(){
        return name;
    }

    public int getPoints(){
        return points;
    }
}
