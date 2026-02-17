/*AsminDeniz Kılıçoğlu */
/*14.12.2025 */
/**
 * Base class for monster game objects
 */
public abstract class Monster extends GameObject {
    protected int damage;

    public Monster(GameGrid grid, int row, int col, char ch) {
        super(grid, row, col, ch);//symbol ne
        this.damage=10;

    }
    
    @Override
    public int getBonus()
    {
        return 1;
    }

    @Override
    public int getDamage(){
        return this.damage;
    }
     // amount by which health is decreased on hitting hero

    /* ToDo */
}