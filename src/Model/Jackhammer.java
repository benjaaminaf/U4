package Model;

public class Jackhammer extends Tool {
    @Override
    public int getDamage(){
        return 2 + getUpgradeLevel();
    }

    @Override
    public boolean canBreak(Rasmassor material){
        return true;
    }
}
