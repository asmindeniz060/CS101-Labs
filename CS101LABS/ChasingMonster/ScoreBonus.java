/*AsminDeniz Kılıçoğlu */
/*14.12.2025 */
/**
 * Increments the score on collision with the hero
 */
public class ScoreBonus extends Bonus {
    private int precedence;
   
    public ScoreBonus(GameGrid grid, int row, int col){
        super(grid, row, col, 'S');//char
        this.precedence=1;
        this.bonus=1;
    }
    
    @Override
    public int getPrecendence(){
        return this.precedence;
    }

     @Override
    public void move(){
    }
}