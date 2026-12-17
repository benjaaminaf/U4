package Model;

public class Pickaxe extends Tool {
    @Override
    public int getDamage(){
        return 1 + getUpgradeLevel();
    }

    @Override
    public boolean canBreak(Rasmassor material){
        return true;
    }
}
