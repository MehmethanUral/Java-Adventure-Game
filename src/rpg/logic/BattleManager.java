package rpg.logic;
import rpg.characters.Player;
import rpg.characters.Enemy;
import rpg.locations.Location;

public class BattleManager {

    private Player player;
    private Enemy enemy;
    private PlayerStats stats;

    public BattleManager(Player player, Enemy enemy) {
        this.player = player;
        this.enemy = enemy;
        this.stats = new PlayerStats();
    }

    public boolean fight(int enemyCount) {
        for (int i = 1; i<= enemyCount; i++){
            this.enemy.setHealth(this.enemy.getOriginalHealth());

            stats.printPlayerStats(this.player);
            stats.printEnemyStats(this.enemy, i);

            while (!this.player.isDead() && !this.enemy.isDead()){
                System.out.println("<H>it or <R>un:  ");
                String selectionCombat = Location.input.nextLine().toLowerCase();

                if (selectionCombat.equals("h")){
                    performAttack();

                    if (this.enemy.getHealth() > 0){
                        performDefense();
                    }
                }
                else if (selectionCombat.equals("r")){
                    return false;
                }
                else {
                    System.out.println("Invalid input!");
                }
            }

            if (this.enemy.isDead()){
                System.out.println("You won");
                giveReward();
            }
            else{
                return false;
            }
        }
        return true;
    }

    private void performAttack(){
        System.out.println("You hit the enemy");
        this.enemy.takeDamage(this.player.getTotalDamage());
        afterHit();
    }

    private void performDefense(){
        System.out.println();
        System.out.println("The monster hit you!");
        int obstacleDamage = this.enemy.getDamage() - this.player.getInventory().getArmorBlock();
        if (obstacleDamage < 0){
            obstacleDamage = 0;
        }
        this.player.takeDamage(obstacleDamage);
        afterHit();
    }

    private void afterHit(){
        System.out.println("Your Health: " + this.player.getHealth());
        System.out.println(this.enemy.getName() + " Health : " + this.enemy.getHealth());
        System.out.println("----------------");
    }

    private void giveReward(){
        int award = ((rpg.interfaces.ILootable) this.enemy).getLoot();
        System.out.println("Your Reward: " + award);
        this.player.setMoney(this.player.getMoney() + award);

        int xpGain = ((rpg.interfaces.IExperience) this.enemy).getXp();
        this.player.gainExp(xpGain);

        System.out.println("Current Money: " + this.player.getMoney());
    }
}
