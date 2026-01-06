package rpg.locations.danger;
import rpg.locations.BattleLoc;
import rpg.characters.Player;
import rpg.characters.monsters.Witch;

public class River extends BattleLoc {

    public River(Player player) {
        super(player, "River", new Witch(),5);
    }
}
