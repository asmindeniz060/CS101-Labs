
import java.util.ArrayList;

public class GameManager {
    
    private int enemyWaveLeft= TowerDefenseGame.ENEMY_WAVES;
    private Tower tower;
    private ArrayList<EnemyWave> Map; 
    /*
     * Initializes the GameManager.
     * Creates a new tower with initial health and score.
     * Prepares an empty map filled with empty enemy waves.
     * Adds the first enemy wave to start the game.
     */
    public GameManager () {
        this.tower = new Tower(TowerDefenseGame.INITIAL_HEALTH, 0, TowerDefenseGame.TOWER_SYMBOL);
        this.Map= new ArrayList<>();
        this.enemyWaveLeft=TowerDefenseGame.ENEMY_WAVES;
        generateEmptyMap();
    }

    /*
     * Fills the map with empty enemy waves.
     */
    private void generateEmptyMap () {
        for(int i = 0 ; i<TowerDefenseGame.COLUMNS;i++ )
        {
            EnemyWave empty = new EnemyWave(0);
            this.Map.add(empty);
        }
    }

    /*
     * Creates a new enemy wave.
     * If hasEnemies is true, a random number of enemies is spawned
     * up to the maximum enemy spawn rate.
     */
    private EnemyWave generateNextEnemyWave (boolean hasEnemies) {
       
        EnemyWave newWave;
        if(hasEnemies){
            int randIdx =TowerDefenseGame.random.nextInt(TowerDefenseGame.MAX_ENEMY_SPAWN_RATE);  
            newWave = new EnemyWave(randIdx);
        }
        else
        {
            newWave = new EnemyWave(0);
        }
        
        return newWave; // placeholder, remove before implementation
    }

    /*
     * Returns the number of enemies left in the wave at the given column index.
     */
    public int getNumberOfEnemies (int index) {
        return Map.get(index).getNumberOfEnemies();
    }

    /*
     * Removes the oldest enemy wave from the map.
     * Adds a new enemy wave at the end of the map.
     * Decreases the count of remaining waves.
     */
    public void addNextEnemyWave () {
        Map.remove(0);
        Map.add(generateNextEnemyWave(this.hasEnemyWavesLeft()));
        this.enemyWaveLeft--;
    }

    /*
     * Attempts to hit an enemy at the given column and row index.
     * Returns 1 if an enemy is hit, and 0 otherwise.
     */
    public int hitEnemy (int columnIndex, int rowIndex) {
        return this.Map.get(columnIndex).hitEnemy(rowIndex); // placeholder, remove before implementation
    }

    /*
     * Returns the tower object used in the game.
     */
    public Tower getTower () {
        return this.tower; 
    }

    /*
     * Returns true if there are still enemy waves left to spawn.
     */
    public boolean hasEnemyWavesLeft () {
        boolean leftEnemy = this.enemyWaveLeft>0;
        return leftEnemy; 
    }

    /*
     * Checks whether the game is over.
     * The game ends if the tower is destroyed or no enemy waves remain.
     */
    public boolean isGameOver () {
        boolean isGameOver;
        if(this.tower.getHealth()==0)
        {
            isGameOver= true;
        }
        else if(this.enemyWaveLeft==0)
        {
            isGameOver=true;
        }
        else 
        {
            isGameOver=false;
        }
        return isGameOver; 
    }

    /*
     *  Reduces the tower's health based on enemies that reached the front column.
     *  Each remaining enemy decreases the tower's health by 1.
     */
    public void handleTowerDamage () {
        this.tower.takeDamage(this.Map.get(0).getNumberOfEnemies());
    }

    // Getters
    public ArrayList<EnemyWave> getEnemyWaves () {
        return this.Map; 
    }

    public int getEnemyWavesLeft () {
        return this.enemyWaveLeft; 
    }
   
}


