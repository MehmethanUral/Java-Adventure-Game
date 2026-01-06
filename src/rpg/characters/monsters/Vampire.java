package rpg.characters.monsters;
import rpg.characters.Enemy;

public class Vampire extends Enemy{

    public Vampire(){
        super(2,"Vampire",15,100);
    }

    @Override
    public int getLoot() {
        return 25;
    }

    @Override
    public int getXp() {
        return 50;
    }
}
