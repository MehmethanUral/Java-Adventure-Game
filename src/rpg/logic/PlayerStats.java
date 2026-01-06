package rpg.logic;
import rpg.characters.Player;
import rpg.characters.Enemy;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class PlayerStats {

    public void printPlayerStats(Player player){
        System.out.println("Player Stats");
        System.out.println("---------------");
        System.out.println("Health : " + player.getHealth());
        System.out.println("Weapon : " + (player.getInventory().getWeapon() != null ? player.getInventory().getWeapon().getName() : "Fist"));
        System.out.println("Damage: " + player.getTotalDamage());
        System.out.println("Armor : " + (player.getInventory().getArmor() != null ? player.getInventory().getArmor().getName() : "None"));
        System.out.println("Blocking: " + player.getInventory().getArmorBlock());
        System.out.println("Money : " + player.getMoney());
    }

    public void printEnemyStats(Enemy enemy, int i){
        System.out.println();
        System.out.println(i + ". " + enemy.getName() + " Stats");
        System.out.println("-----------------");
        System.out.println("Health : " + enemy.getHealth());
        System.out.println("Damage : " + enemy.getDamage());
    }
}
