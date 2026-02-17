/*AsminDeniz Kılıçoğlu */
/*14.12.2025 */
/**
 * Implements a health bonus which increases hero's health on collision
 */
public class HealthBonus extends Bonus {
    private int precedence;
    

    public HealthBonus(GameGrid grid, int row, int col){
        super(grid,row,col,'H');//char
        this.precedence=3;
        this.bonus=10;
    }
    
    
    
    @Override
    public int getPrecendence(){
        return this.precedence;
    }

     @Override
    public void move(){
        
    }
    /* ToDo */
}