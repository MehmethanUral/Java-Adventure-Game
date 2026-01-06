package rpg.characters.monsters;
import rpg.characters.Enemy;

public class Witch extends Enemy{

    public Witch(){
        super(3,"Witch",20,140);
    }

    @Override
    public int getLoot() {
        return 40;
    }

    @Override
    public int getXp() {
        return 100;
    }
}
