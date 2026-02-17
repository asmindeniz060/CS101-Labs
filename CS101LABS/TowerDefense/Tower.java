

public class Tower {
    private int health;
    private int score;
    private String symbol;
    
    // Instance variables
   

    /*
     * Initializes the Tower with a specified health, score and symbol.
     * When initializing the health variable, call setHealth to prevent negative values.
     */
    public Tower (int ahealth, int ascore, String asymbol) {
        this.health = ahealth;
        this.score=ascore;
        this.symbol=asymbol;     
    }

    /*
     * Returns true if the tower's health is greater than zero, otherwise false.
     */
    public boolean isStanding () {
        return this.health>0; 
    }

    /*
     * Takes a damage value and decreases the tower's health by that amount.
     * The health value should never go below zero.
     */
    public void takeDamage (int damage) {
        if(this.health>0)
        {
            this.health = this.health-damage;
            if(this.health < 0)
            {
                this.health=0;
            }
        }
    }

    /*
     * Increases the tower's score by the given value.
     */
    public void incrementScore (int score) {
        this.score = this.score+score;
        
    }

    /*
     * Returns a string representation of the tower,
     * including its symbol, health, and score.
     */
    @Override
    public String toString () {
        
        String towerS = "Tower: symbol(" + getSymbol()+ "), health(" +getHealth() + "), score("+getScore()+")"; 
        return towerS; // placeholder, remove before implementation
    }

    // Getters & Setters
    public String getSymbol () {
        return this.symbol; 
    }

    public int getScore () {
        
        return this.score; 
    }

    public void setScore (int score) {
        this.score=this.score+score;
    }

    public int getHealth () {
        return this.health; 
    } 

    /*
     * Sets the tower's health to the given value.
     * The health value must not be negative.
     */
    public void setHealth (int health) {
        this.health=this.health+health;  
    }

}
