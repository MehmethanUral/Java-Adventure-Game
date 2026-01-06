package rpg.items.armors;
import rpg.items.Item;

public abstract class Armor extends Item {
    private int block;

    public Armor(String name,int id, int block, int price) {
        super(name, id, price);
        this.block = block;
    }

    public int getBlock() {
        return block;
    }
    public void setBlock(int block) {
        this.block = block;
    }
}
