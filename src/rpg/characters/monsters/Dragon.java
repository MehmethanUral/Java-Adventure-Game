package rpg.characters.monsters;
import rpg.characters.Enemy;

public class Dragon extends Enemy {
    public Dragon(){
        super(4,"Dragon",30,300);
    }

    @Override
    public int getLoot(){
        return 1000;
    }

    @Override
    public int getXp(){
        return 500;
    }
}
