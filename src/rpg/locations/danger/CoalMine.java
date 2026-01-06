package rpg.locations.danger;
import rpg.locations.BattleLoc;
import rpg.characters.Player;
import rpg.characters.monsters.Dragon;

public class CoalMine extends BattleLoc {
    public CoalMine(Player player) {
        super(player, "Coal Mine", new Dragon(),1);
    }
}
