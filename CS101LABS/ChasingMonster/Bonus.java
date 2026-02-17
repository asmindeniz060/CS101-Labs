/*AsminDeniz Kılıçoğlu */
/*14.12.2025 */
/**
 * Base class for bonus game objects
 */
public abstract class Bonus extends GameObject {
    protected int power; // health or score amount
    protected int bonus;

    public Bonus(GameGrid grid, int row, int col,char ch)
    {
        super(grid,row,col,ch);
    }
    @Override
    public int getDamage(){return 1;}//silence

    @Override
    public int getBonus()
    {
        return this.bonus;
    }

    /* ToDo */
}