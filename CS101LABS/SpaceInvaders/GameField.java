/*Asmin Deniz Kılıçoğlu */
/*6.12.2025 */
import java.util.List;
import java.util.Random;

/**
 * The GameField class manages the core gameplay logic and keeps track of all
 * active entities in the game (SpaceShip, Enemies, and Bullets).
 * It acts as a container for the game's state, handling spawning, movement,
 * and collisions.
 *
 * Responsibilities:
 *  - Spawning new enemies
 *  - Detecting and handling collisions
 *  - Tracking the player’s score
 */
public class GameField {
    /** Reference to the player’s spaceship (controlled by the user). */
    private final SpaceShip spaceShip;

    /** List of all active enemy objects currently on the field. */
    private final List<Enemy> enemies;

    /** List of all bullets currently fired by the spaceship. */
    private final List<Bullet> bullets;

    /** Player’s score, increased whenever an enemy is destroyed. */
    private int score;

    /**
     * Constructs a new GameField with the player’s ship and shared entity lists.
     *
     * @param spaceShip  the player’s spaceship
     * @param enemies    list of all enemy objects
     * @param bullets    list of all bullet objects
     */
    public GameField(SpaceShip spaceShip, List<Enemy> enemies, List<Bullet> bullets) {
        this.spaceShip = spaceShip;
        this.enemies = enemies;
        this.bullets = bullets;
        this.score = 0;
    }

    /**
     * Spawns a fixed number of new enemies at the top of the grid each turn.
     * Enemies are placed in random horizontal positions, but never stacked
     * directly on top of each other in the same column.
     */
    public void spawnEnemies() {
        Random rand = new Random();
        for(int i=0; i<GameEngine.ENEMY_PER_ROW; i++)
        {
            int x =rand.nextInt(GameEngine.WIDTH);
            Enemy newE = new Enemy(x, 0 );
            for(int j= 0;j<this.enemies.size();j++)
            {
                if(this.enemies.get(j).collidesWith(newE))
                {
                    i--;
                    break;
                }
            }
            this.enemies.add(newE);
        }
    }

    /**
     * Checks whether any enemy has collided with the player's spaceship.
     * If a collision is detected:
     *  - The enemy is removed.
     *  - The spaceship loses one health point.
     *
     * @return true if a collision occurred; false otherwise
     */
    public boolean checkSpaceShipCollusion() {
        for(int i = 0; i<this.enemies.size();i++)
        {
            if(this.enemies.get(i).attack(spaceShip))
            {
                this.enemies.remove(i);
                this.spaceShip.setHealth(-1);
                return true;
            }
        }
        return  false;
    }

    /**
     * Checks for bullet–enemy collisions.
     * If a bullet hits an enemy:
     *  - Both are removed from the field.
     *  - The player’s score increases by one.
     *
     * @return number of enemies destroyed this turn
     */
    public int checkBulletCollusion() {
        int destroyed=0;
        for (int i = this.bullets.size()-1; i>=0; i--) {
            for(int j =this.enemies.size()- 1; j>=0 ;j--)
            {
                if(i>=0 && i<this.bullets.size()&&bullets.get(i).collidesWith(this.enemies.get(j)))
                {
                    destroyed++;
                    this.enemies.remove(j);
                    this.bullets.remove(i);
                    this.score++;
                }
            }
        }
        return  destroyed;
    }

    /** @return the current player score. */
    public int getScore() {
        return this.score;
    }
}
