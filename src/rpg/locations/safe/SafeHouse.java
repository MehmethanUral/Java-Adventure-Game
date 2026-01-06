package rpg.locations.safe;
import rpg.locations.NormalLoc;
import rpg.characters.Player;

public class SafeHouse extends NormalLoc{

    public SafeHouse(Player player){
        super(player, "Safe House");
    }

    @Override
    public boolean onLocation(){
        System.out.println("--------------------------------");
        System.out.println("You are in a safe house!");
        System.out.println("Your life has been renewed!");
        System.out.println("--------------------------------");

        this.getPlayer().setHealth(this.getPlayer().getOriginalHealth());
        return true;
    }
}
