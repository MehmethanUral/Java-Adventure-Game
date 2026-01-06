package rpg.logic;
import rpg.characters.Player;
import rpg.locations.Location;
import rpg.locations.danger.CoalMine;
import rpg.locations.safe.SafeHouse;
import rpg.locations.safe.ToolStore;
import rpg.locations.danger.Cave;
import rpg.locations.danger.Forest;
import rpg.locations.danger.River;
import java.util.Scanner;
import rpg.utils.FileIO;

public class Game {
    private Scanner input = new Scanner(System.in);

    public void start(){
        System.out.println("Welcome to the Text-Game!");
        System.out.println("Please enter your name: ");
        String name = input.nextLine();

        Player player = new Player(name);
        System.out.println("Dear " + player.getName() + ", welcome to this dark and foggy island!");

        player.selectChar();

        Location location = null;

        while (true){
            player.printInfo();
            System.out.println();
            System.out.println("LOCATIONS");
            System.out.println();
            System.out.println("1 - Safe House --> No enemies, heal HP.");
            System.out.println("2 - Item Shop --> You can buy Weapons or Armor!");
            System.out.println("3 - Cave --> Kill Zombies, Reward <15 Money and 25 XP>");
            System.out.println("4 - Forest --> Kill Vampires, Reward <25 Money and 50 XP>");
            System.out.println("5 - River --> Kill Witches, Reward <40 Money and 100 XP>");
            System.out.println("6 - Coal Mine --> BOSS ZONE! be careful!, Dragon lives here!");
            System.out.println("0 - Log Out --> End the game.");
            System.out.println("Please select the location you want to go to: ");

            int selection = input.nextInt();
            input.nextLine();

            switch (selection){
                case 0:
                    location = null;
                    break;
                case 1:
                    location = new SafeHouse(player);
                    break;
                case 2:
                    location = new ToolStore(player);
                    break;
                case 3:
                    location = new Cave(player);
                    break;
                case 4:
                    location = new Forest(player);
                    break;
                case 5:
                    location = new River(player);
                    break;
                case 6:
                    location = new CoalMine(player);
                    break;
                default:
                    System.out.println("Please select a valid option!");
                    continue;
            }

            if (location == null){
                System.out.println("Good Bye!");

                FileIO.writeResult(player);
                break;
            }

            if (!location.onLocation()){

                if (!player.isDead()){
                    System.out.println("\nVICTORY! YOU HAVE COMPLETED THE GAME!");
                }
                else {
                    System.out.println("GAME OVER");
                }

                FileIO.writeResult(player);
                break;
            }
        }
    }
}
