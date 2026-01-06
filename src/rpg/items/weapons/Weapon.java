package rpg.items.weapons;
import rpg.items.Item;

public abstract class Weapon extends Item {
    private int damage;

    public Weapon(String name,int id, int price, int damage) {
        super(name, id, price);
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }
    public void setDamage(int damage) {
        this.damage = damage;
    }
}
