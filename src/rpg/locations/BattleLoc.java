package rpg.locations;
import rpg.characters.Player;
import rpg.characters.Enemy;
import rpg.logic.BattleManager;
import java.util.Random;

public abstract class BattleLoc extends Location {
    private Enemy enemy;
    private int maxEnemy;

    public BattleLoc(Player player, String name, Enemy enemy, int maxEnemy){
        super(player, name);
        this.enemy = enemy;
        this.maxEnemy = maxEnemy;
    }

    @Override
    public boolean onLocation(){
        int obsNumber = this.randomObstacleNumber();

        System.out.println("You are here:" + this.getName());
        System.out.println("Be careful! There are " + obsNumber + " living here!");
        System.out.println("<F>ight or <R>un : ");

        String selectCase = Location.input.nextLine().toLowerCase();

        if (selectCase.equals("f")){
            BattleManager bm = new BattleManager(this.getPlayer(), this.enemy);

            if (bm.fight(obsNumber)){
                System.out.println("You have defeated all enemies in " + this.getName() + " area!");
            }
        }

        if (this.getEnemy().getName().equals("Dragon") && this.getEnemy().getHealth() <= 0){
            System.out.println("*************************************************");
            System.out.println("CONGRATULATIONS! YOU KILLED THE DRAGON!");
            System.out.println("*************************************************");
            return false;
        }

        if (this.getPlayer().isDead()){
            System.out.println("You are death");
            return false;
        }
        return true;
    }

    public int randomObstacleNumber(){
        Random r = new Random();
        return  r.nextInt(this.maxEnemy) + 1;
    }

    public Enemy getEnemy(){
        return enemy;
    }
    public void setEnemy(Enemy enemy){
        this.enemy = enemy;
    }

    public int getMaxEnemy(int maxEnemy){
        return maxEnemy;
    }
    public void setMaxEnemy(int maxEnemy){
        this.maxEnemy = maxEnemy;
    }
}
