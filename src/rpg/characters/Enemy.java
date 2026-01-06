package rpg.characters;
import rpg.interfaces.ILootable;
import rpg.interfaces.IExperience;

public abstract class Enemy extends GameChar implements ILootable, IExperience {
    private int originalHealth;

    public Enemy(int id, String name, int damage, int health) {
        super(id, name, damage, health, 0);
        this.originalHealth = health;
    }

    public int getOriginalHealth() {
        return originalHealth;
    }

    @Override
    public abstract int getLoot();

    @Override
    public abstract int getXp();
}
