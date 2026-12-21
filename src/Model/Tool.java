package Model;

public abstract class Tool {
    private int upgradeLevel;

    public Tool(){
        upgradeLevel = 0;
    }
    public abstract int getDamage();

    public abstract boolean canBreak(Rasmassor material);

    public void upgrade(){
        upgradeLevel++;
    }

    public int getUpgradeLevel(){
        return upgradeLevel;
    }
}
