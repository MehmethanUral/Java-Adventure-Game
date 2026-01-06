package rpg.characters;
import rpg.characters.heroes.Knight;
import rpg.characters.heroes.Archer;
import rpg.characters.heroes.Wizard;
import rpg.interfaces.IDamageable;
import rpg.items.Inventory;
import java.util.Scanner;

public class Player implements IDamageable {

    private int damage;
    private int health;
    private int originalHealth;
    private int money;
    private String name;
    private String charName;
    private Scanner input = new Scanner(System.in);
    private Inventory inventory;

    private int level;
    private int exp;
    private int nextLevelUp;

    public Player(String name) {
        this.name = name;
        this.inventory = new Inventory();
        this.level = 1;
        this.exp = 0;
        this.nextLevelUp = 100;
    }

    public void selectChar() {
        GameChar[] charList = {
                new Wizard(),
                new Archer(),
                new Knight(),
        };

        System.out.println("----------------------------------------------------------------");
        System.out.println("CHARACTERS");
        System.out.println("----------------------------------------------------------------");

        for (GameChar gameChar : charList) {
            System.out.println(
                    "ID: " + gameChar.getId() +
                    "\t Character: " + gameChar.getName() +
                    "\t Damage: " + gameChar.getDamage() +
                    "\t Health: " + gameChar.getHealth() +
                    "\t Money: " + gameChar.getMoney()
            );
        }

        System.out.println("----------------------------------------------------------------");
        System.out.print("Please choose a character (enter ID): ");

        int selectChar = input.nextInt();

        while (selectChar < 1 || selectChar > 3) {
            System.out.println("Invalid input! Please enter a valid ID (1-3).");
            System.out.print("Please choose a character (enter ID): ");
            selectChar = input.nextInt();
        }

        switch (selectChar) {
            case 1:
                initPlayer(new Wizard());
                break;
            case 2:
                initPlayer(new Archer());
                break;
            case 3:
                initPlayer(new Knight());
                break;
        }

        System.out.print("Selected Character: " + this.getCharName());
    }

    public void initPlayer(GameChar gameChar) {
        this.setDamage(gameChar.getDamage());
        this.setHealth(gameChar.getHealth());
        this.setOriginalHealth(gameChar.getHealth());
        this.setMoney(gameChar.getMoney());
        this.setCharName(gameChar.getName());
    }

    public void printInfo(){
        System.out.println(
                        "\tLvl: " + this.level +
                        "\tExp: " + this.exp + "/" + this.nextLevelUp +
                        "\tWeapon: " + (this.getInventory().getWeapon() != null ? this.getInventory().getWeapon().getName() : "Fist") +
                        "\tArmor: " + (this.getInventory().getArmor() != null ? this.getInventory().getArmor().getName() : "None") +
                        "\t Blocking: " + (this.getInventory().getArmor() != null ? this.getInventory().getArmor().getBlock() : "0") +
                        "\t Damage: " + this.getTotalDamage() +
                        "\t Health: " + this.getHealth() +
                        "\t Money: " + this.getMoney());
    }

    public void gainExp(int amount) {
        this.exp += amount;
        System.out.println("You gained " + amount + " XP!");

        while(this.exp >= this.nextLevelUp) {
            levelup();
        }
    }

    private void levelup() {
        this.level++;
        this.exp -= this.nextLevelUp;
        this.nextLevelUp *= 1.5;

        System.out.println("\n LEVEL UP! You are now Level " + this.level);

        this.originalHealth += 20;
        this.health = this.originalHealth;
        System.out.println("Max Health increased by +20 and restored!");

        this.damage += 5;
        System.out.println("Damage increased by +5!");
    }

    public int getTotalDamage(){
        int damage = this.getDamage();

        if (this.getInventory().getWeapon() != null){
            damage += this.getInventory().getWeapon().getDamage();
        }
        return damage;
    }

    @Override
    public void takeDamage(int damage) {
        this.health -= damage;

        if (this.health < 0) {
            this.health = 0;
        }
    }

    @Override
    public boolean isDead(){
        return this.health <= 0;
    }

    public int getDamage() {
        return damage;
    }
    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getHealth() {
        return health;
    }
    public void setHealth(int health) {
        if(health < 0){
            health = 0;
        }
        this.health = health;
    }

    public int getOriginalHealth() {
        return originalHealth;
    }
    public void setOriginalHealth(int originalHealth) {
        this.originalHealth = originalHealth;
    }

    public int getMoney() {
        return money;
    }
    public void setMoney(int money) {
        this.money = money;
    }

    public String getCharName() {
        return charName;
    }
    public void setCharName(String charName) {
        this.charName = charName;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public Inventory getInventory() {
        return inventory;
    }
    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public int getLevel() {
        return level;
    }

    public int getExp() {
        return exp;
    }
}