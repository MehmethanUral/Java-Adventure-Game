package rpg.locations.danger;
import rpg.locations.BattleLoc;
import rpg.characters.Player;
import rpg.characters.monsters.Vampire;

public class Forest extends BattleLoc {

    public Forest(Player player) {
        super(player, "Forest", new Vampire(), 5);
    }
}
