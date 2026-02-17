/*AsminDeniz Kılıçoğlu */
/*14.12.2025 */
import java.util.ArrayList;

/**
* Implements a monster following the hero with a certain probability on each round
*/
public class ChasingMonster extends Monster {
    private int precedence;
    

    public ChasingMonster(GameGrid grid, int row, int col) {
        super(grid, row, col, 'C');
        this.precedence=4;
    }

    
    @Override
    public int getPrecendence(){
        return this.precedence;
    }

    @Override
    public void move(){
        double random = Math.random();

        if(random>0.33)
        {
            ArrayList<Integer> directions = new ArrayList<>();
            if(this.heroRow>this.row)
            {
                directions.add(1);
            }
            else if(this.heroRow<this.row)
            {
                directions.add(2);
            }
            if(this.heroCol>this.col)
            {
                directions.add(3);
            }
            else if(this.heroCol<this.col)
            {
                directions.add(4);
            }
            if(directions.size()>0){
                int direction = directions.get((int)(Math.random()*directions.size()));
            if(direction==1)
            {
                this.row+=1;
            }
            else if(direction==2)
            {
                this.row-=1;
            }
            else if(direction==3)
            {
                this.col+=1;
            }
            else if(direction==4)
            {
                this.col-=1;
            }

            }
            
            
            
        }

        }
        
    }

    
