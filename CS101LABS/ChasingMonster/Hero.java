/*AsminDeniz Kılıçoğlu */
/*14.12.2025 */
/**
 * Implements the hero (the player) of the game. Can move in one of four
 * directions in each round. Aims to reach the target location on the grid.
 */
public class Hero extends GameObject {
    private int health = 100;
    private int score = 0;
    private int precedence ;
    private char direction;

    public Hero(GameGrid grid, int row, int col) {
        super(grid, row, col, 'P');
        this.precedence=5;
    }

    public void setDirection(char ch){
        this.direction=ch;
    }

    public boolean isAlive()
    {
        return this.health>0;
    }

    @Override
    public int getPrecendence()
    {
        return this.precedence;
    }
    
    @Override
    public void move(){
        if(this.direction=='w'&&this.row!=0)
        {
            this.row=this.row-1;
        }
        else if(this.direction=='a'&&this.col!=0)
        {
            this.col=this.col-1;
        }
        else if(this.direction=='s'&&this.row!=5)
        {
            this.row=this.row+1;
        }
        else if(this.direction=='d'&&this.col!=9)
        {
            this.col=this.col+1;
        }
        
    }
    @Override
    public int getDamage(){return 1;}//silence
        
    public boolean isTargetReached(){
        return this.row==5 && this.col==9;
    }

    public void takeDamage(int dmg){
        this.health= this.health-dmg;
    }

    public void addHealth(int hlth){
        this.health=this.health+hlth;
    }

    public int getScore(){
        return this.score;
    }
    public int getHealth()
    {
        return this.health;
    }

    public void increaseScore(int scr){
        this.score=this.score+scr;
    }

    @Override
    public int getBonus()
    {
        return 1;
    }

    /* ToDo */
}