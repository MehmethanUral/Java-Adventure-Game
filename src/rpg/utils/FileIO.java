package rpg.utils;
import rpg.characters.Player;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

public class FileIO {

    public static void writeResult(Player player){

        File file = new File("game_result.txt");

        try(FileWriter fileWriter = new FileWriter(file, true);

            PrintWriter printWriter = new PrintWriter(fileWriter)){

            printWriter.println("=== Game Results ===");
            printWriter.println("Player Name: " + player.getName());
            printWriter.println("Character: " + player.getCharName());
            printWriter.println("Money: " + player.getMoney());
            printWriter.println("Player Health: " + player.getHealth());
            String armorName = (player.getInventory().getArmor() != null ? player.getInventory().getArmor().getName() : "None");
            String weaponName = (player.getInventory().getWeapon() != null ? player.getInventory().getWeapon().getName() : "None");
            printWriter.println("Inventory: " + weaponName + " / " + armorName);
            printWriter.println("=============================");

            System.out.println("Game result saved to 'game_results.txt'.");


        } catch (IOException e){
            System.out.println("Error saving game result: " + e.getMessage());
        }
    }
}
