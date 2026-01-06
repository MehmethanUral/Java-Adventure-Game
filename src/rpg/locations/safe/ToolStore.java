package rpg.locations.safe;
import rpg.exceptions.InsufficientMoneyException;
import rpg.exceptions.InventoryFullException;
import rpg.locations.Location;
import rpg.locations.NormalLoc;
import rpg.characters.Player;
import rpg.items.weapons.Arrow;
import rpg.items.weapons.Sword;
import rpg.items.weapons.Wand;
import rpg.items.weapons.Weapon;
import rpg.items.armors.Armor;
import rpg.items.armors.HeavyArmor;
import rpg.items.armors.LightArmor;
import rpg.items.armors.MageArmor;

public class ToolStore extends NormalLoc {

    public ToolStore(Player player) {
        super(player, "Tool Store");
    }

    @Override
    public boolean onLocation() {
        System.out.println("------- Welcome to the store! -------");
        boolean showMenu = true;
        while (showMenu) {
            System.out.println("1 - Weapons");
            System.out.println("2 - Armors");
            System.out.println("3 - Log Out");
            System.out.println("Your choice:");

            int selectCase = Location.input.nextInt();

            while (selectCase < 1 || selectCase > 3) {
                System.out.println("Please enter a number between 1 and 2");
                selectCase = Location.input.nextInt();
            }
            switch (selectCase) {
                case 1:
                    printWeapon();
                    buyWeapon();
                    break;
                case 2:
                    printArmor();
                    buyArmor();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    showMenu = false;
                    break;
            }
        }
        return true;
    }

    public void printWeapon() {
        System.out.println("Weapons:");
        Weapon[] weaponsList = {
                new Arrow(),
                new Sword(),
                new Wand()
        };

        for (Weapon w : weaponsList) {
            System.out.println(w.getId() + " - " + w.getName() + " <Money : " + w.getPrice() + " , Damage: " + w.getDamage() + ">");
        }
        System.out.println("0 - Exit");
    }

    public void buyWeapon() {
        System.out.println("Select a weapon:");
        int selectWeaponID = Location.input.nextInt();
        while (selectWeaponID < 0 || selectWeaponID > 3) {
            System.out.println("Please enter a number between 1 and 3");
            selectWeaponID = Location.input.nextInt();
        }

        if (selectWeaponID != 0) {
            Weapon selectedWeapon = null;

            switch (selectWeaponID) {
                case 1:
                    selectedWeapon = new Arrow();
                    break;
                case 2:
                    selectedWeapon = new Sword();
                    break;
                case 3:
                    selectedWeapon = new Wand();
                    break;
            }

            if (selectedWeapon != null) {
                try {
                    if (selectedWeapon.getPrice() > this.getPlayer().getMoney()) {
                        throw new InsufficientMoneyException("You don't have enough money!");
                    }

                    this.getPlayer().getInventory().addItem(selectedWeapon);

                    System.out.println(selectedWeapon.getName() + " you bought the weapon!");

                    int balance = this.getPlayer().getMoney() - selectedWeapon.getPrice();
                    this.getPlayer().setMoney(balance);

                    System.out.println("Remaining Money: " + this.getPlayer().getMoney());

                } catch (InsufficientMoneyException e) {
                    System.out.println(e.getMessage());
                } catch (InventoryFullException e){
                    System.out.println("ERROR: " + e.getMessage());
                    System.out.println("You couldn't buy the item because your bag is full!");
                }
            }
        }
    }

    public void printArmor() {
        System.out.println("Armors:");
        Armor[] armorsList = {
                new LightArmor(),
                new MageArmor(),
                new HeavyArmor()
        };

        for (Armor armor : armorsList) {
            System.out.println(armor.getId() + " - " + armor.getName() + " <Money : " + armor.getPrice() + " , Armor: " + armor.getBlock() + ">");
        }

        System.out.println("0 - Exit");
    }

    public void buyArmor() {
        System.out.println("Select a armor:");
        int selectArmorID = Location.input.nextInt();
        while (selectArmorID < 0 || selectArmorID > 3) {
            System.out.println("Please enter a number between 1 and 3");
            selectArmorID = Location.input.nextInt();
        }

        if (selectArmorID != 0) {
            Armor selectedArmor = null;
            switch (selectArmorID) {
                case 1:
                    selectedArmor = new LightArmor();
                    break;
                case 2:
                    selectedArmor = new MageArmor();
                    break;
                case 3:
                    selectedArmor = new HeavyArmor();
                    break;
            }

            if (selectedArmor != null) {
                try {
                    if (selectedArmor.getPrice() > this.getPlayer().getMoney()) {
                        throw new InsufficientMoneyException("You don't have enough money!");
                    }

                    this.getPlayer().getInventory().addItem(selectedArmor);

                    System.out.println(selectedArmor.getName() + " you bought the armor!");

                    int balance = this.getPlayer().getMoney() - selectedArmor.getPrice();
                    this.getPlayer().setMoney(balance);

                    System.out.println("Remaining Money: " + this.getPlayer().getMoney());

                } catch (InsufficientMoneyException e) {
                    System.out.println(e.getMessage());
                } catch (InventoryFullException e){
                    System.out.println("ERROR: " + e.getMessage());
                    System.out.println("You couldn't buy the item because your bag is full!");
                }
            }
        }
    }
}