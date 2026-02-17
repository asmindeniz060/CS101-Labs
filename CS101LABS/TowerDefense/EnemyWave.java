

public class EnemyWave {
    private String [] enemyWave;
    private int numberOfEnemies;
    
    // Instance variable
    // TODO: Implement variable
     
    /*
     * Initializes an EnemyWave with a given number of enemies.
     * Enemies are first placed into the array and then shuffled randomly.
     */
    public EnemyWave (int anumberOfEnemies) {
        this.enemyWave = new String[TowerDefenseGame.ROWS];
        this.numberOfEnemies = anumberOfEnemies;
        initializeWave(this.numberOfEnemies);
        shuffleArray();
    } 
    
    /*
     * Fills the wave array with enemies for the first 'numberOfEnemies' positions
     * and empty symbols in the remaining positions.
     */
    private void initializeWave (int numberOfEnemies) {
        
        for(int i = 0; i<TowerDefenseGame.ROWS;i++)
        {
            if(i<numberOfEnemies)
            {
                this.enemyWave [i] = TowerDefenseGame.ENEMY_SYMBOL;
            }
            else{
                this.enemyWave[i]=TowerDefenseGame.EMPTY_SYMBOL;
            }
        }
    }

    /*
     * Randomly shuffles the positions of enemies and empty symbols
     * using Fisher–Yates shuffle algorithm.
     */
    private void shuffleArray () {
        for(int i = TowerDefenseGame.ROWS-1 ;i>0;i-- )
        {
            int randIdx =TowerDefenseGame.random.nextInt(i);
            String temp = this.enemyWave[randIdx];
            this.enemyWave [randIdx]= this.enemyWave[i];
            this.enemyWave[i]=temp;
        }
    }    

    /*
     * Attempts to hit an enemy at the given index.
     * If an enemy is present, it is replaced with an empty symbol and the method returns 1. 
     * Otherwise, it returns 0.
     */
    public int hitEnemy (int index) {
        if(this.enemyWave[index].equals(TowerDefenseGame.ENEMY_SYMBOL))
        {
            this.enemyWave[index]=TowerDefenseGame.EMPTY_SYMBOL;
            this.numberOfEnemies--;
            return 1;
        }
        else
        {
            return 0;
        }
    }

    /*
     * Counts and returns the number of enemies still alive in this wave.
     */
    public int getNumberOfEnemies () {
       return this.numberOfEnemies; 
    }

    // Getter
    public String[] getEnemyWave () {
        return this.enemyWave; 
    }
    
}

