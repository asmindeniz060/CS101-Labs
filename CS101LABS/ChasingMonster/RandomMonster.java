/*AsminDeniz Kılıçoğlu */
/*14.12.2025 */
/**
 * Implements a monster that moves randomly on the grid
 */
public class RandomMonster extends Monster {
    private int precedence;

    public RandomMonster(GameGrid grid, int row, int col){
        super(grid,row,col,'R');//char bak yine

        this.precedence=2;
    }
    
    
    @Override
    public int getPrecendence(){
        return this.precedence;
    }

     @Override
    public void move(){
        double random = Math.random();
        if(random<0.25&&this.row!=0)
        {
            this.row=this.row-1;
        }
        else if(random<0.50&&this.col!=0)
        {
            this.col=this.col-1;
        }
        else if(random<0.75&&this.row!=5)
        {
            this.row=this.row+1;
        }
        else if(this.col!=9)
        {
            this.col=this.col+1;
        }
    }
}