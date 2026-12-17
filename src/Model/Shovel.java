package Model;

public class Shovel extends Tool {
    @Override
    public int getDamage(){
        return 1 + getUpgradeLevel();
    }

    @Override
    public boolean canBreak(Rasmassor material){
        return material != Rasmassor.Järn;
    }
}
