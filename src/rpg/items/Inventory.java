package rpg.items;
import rpg.items.weapons.Weapon;
import rpg.items.armors.Armor;
import rpg.exceptions.InventoryFullException;
import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private Weapon activeWeapon;
    private Armor activeArmor;
    private List<Item> items;
    private final int MAX_ITEMS = 5;

    public Inventory() {
        this.activeWeapon = null;
        this.activeArmor = null;
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) throws InventoryFullException {
        if (this.items.size() >= MAX_ITEMS) {
            throw new InventoryFullException("Inventory Full");
        }
        this.items.add(item);

        System.out.println(item.getName() + " added to Inventory" + this.items.size() + "/5");
        // son alınan item direkt kuşanılır
        equipItem(item);
    }

    public void equipItem(Item item){
        if (item instanceof Weapon){
            this.activeWeapon = (Weapon) item;

            System.out.println(item.getName() + " equipped weapon");
        }
        else if(item instanceof Armor){
            this.activeArmor = (Armor) item;
            System.out.println(item.getName() + " equipped armor");
        }
    }

    public Weapon getWeapon(){
        return activeWeapon;
    }
    public void setWeapon(Weapon weapon) {
        this.activeWeapon = weapon;
    }

    public Armor getArmor(){
        return activeArmor;
    }
    public void setArmor(Armor armor) {
        this.activeArmor = armor;
    }

    public int getArmorBlock(){
        if (this.activeArmor == null){
            return 0;
        }
        return activeArmor.getBlock();
    }

    public List<Item> getItems(){
        return items;
    }
}
