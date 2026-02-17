/*AsminDeniz Kılıçoğlu */
/*14.12.2025 */
/**
 * Base class for all game objects including the hero
 */
public abstract class GameObject {
    protected GameGrid grid; // grid on which this game object is on
    protected int row, col; // coordinates on grid
    protected char symbol; // symbol with which we display this game object
    protected int heroCol;
    protected  int heroRow;

    public GameObject(GameGrid grid, int row, int col, char symbol) {
        this.grid = grid;
        this.row = row;
        this.col = col;
        this.symbol = symbol;
    }

    public void setRowColHero(Hero hero)
    {
        heroCol=hero.getCol();
        heroRow=hero.getRow();
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public char getSymbol() { return symbol; }

    // returns the distinct precendence for a specific game object type
    public abstract int getPrecendence(); 

    // some game objects move in each round
    public abstract void move();
    public abstract int getDamage();
    public abstract int getBonus();

    // by default, on every collision one object gets destroyed, other (one with higher
    // precedence) survives
    public void handleCollision(GameObject obj) {//sıkıntı
        
        if(this.getSymbol()=='P'&&obj.getSymbol()=='C' )
        {
            return;
        }

        if (doesSurviveOnCollision(this, obj)) {
            this.grid.removeGameObject(obj);
        }
        else {
            this.grid.removeGameObject(this);
        }
    }

    // checks which of two non-hero game objects survives on collision; returns true
    // if obj survives and obj2 gets destroyed, false otherwise. 
    public static boolean doesSurviveOnCollision(GameObject obj, GameObject obj2) {
        if (obj.getPrecendence() >= obj2.getPrecendence()) {
            return true;
        }
        return false;
    }
}
