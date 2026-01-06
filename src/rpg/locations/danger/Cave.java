package rpg.locations.danger;
import rpg.locations.BattleLoc;
import rpg.characters.Player;
import rpg.characters.monsters.Zombie;

public class Cave extends BattleLoc {

    public Cave(Player player) {
        super(player, "Cave", new Zombie(),5);
    }
}
