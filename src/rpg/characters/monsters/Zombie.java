package rpg.characters.monsters;
import rpg.characters.Enemy;

public class Zombie extends Enemy{

    public Zombie(){
        super(1,"Zombie",10,55);
    }

    @Override
    public int getLoot() {
        return 15;
    }

    @Override
    public int getXp() {
        return 25;
    }
}