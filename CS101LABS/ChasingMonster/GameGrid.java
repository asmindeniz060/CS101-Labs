import java.util.*;
/*AsminDeniz Kılıçoğlu */
/*14.12.2025 */
/**
 * Implements a grid for the maze in our game.
 */
public class GameGrid {
    // constants
    public static String HERO_SYMBOL = "😍";
    public static String RANDOM_MONSTER_SYMBOL = "👿";
    public static String CHASING_MONSTER_SYMBOL = "👹";
    public static String HEALTH_BONUS_SYMBOL = "💛";
    public static String SCORE_BONUS_SYMBOL = "💰";
    public static String FINISH_SYMBOL = "🏁";
    public static String WINNER_SYMBOL = "🥳";
    public static String LOSER_SYMBOL = "🥴️";

    // instance variables
    private int width, height; // dimensions of grid: # of columns & rows, resp.
    private ArrayList<GameObject> objects; // first one is always the hero
    private ArrayList<GameObject> queuedObjectsForRemoval;

    public GameGrid(int width, int height) {
        this.width = width;
        this.height = height;
        this.objects = new ArrayList<>();
        this.objects.add(new Hero(this, 0, 0));
        this.queuedObjectsForRemoval = new ArrayList<>();
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public Hero getHero() { return (Hero)this.objects.get(0); }
   
    public void removeGameObject(GameObject obj) {
        this.queuedObjectsForRemoval.add(obj);
    } 

    private void addGameObject(GameObject obj) {
        objects.add(obj);
    }

    public void spawnMonster(int row, int col) {
        Monster monster;
        if (Math.random() < 0.5) {
            monster = new RandomMonster(this, row, col);
        }
        else {
            monster = new ChasingMonster(this, row, col);
        }
        addGameObject(monster);
    }

    public void spawnBonus(int row, int col) {
        Bonus bonus;
        if (Math.random() < 0.5) {
            bonus = new HealthBonus(this, row, col);
        }
        else {
            bonus = new ScoreBonus(this, row, col);
        }
        addGameObject(bonus);
    }

    public void spawnGameObject() {
        int row, col;

        do {
            row = (int)(Math.random() * height);
            col = (int)(Math.random() * width);
        } while (isOccupied(row,col));

        if (Math.random() < 0.5) {
            spawnMonster(row, col);
        }
        else {
            spawnBonus(row, col);
        }
    }

    public boolean isOccupied(int row, int col) {
        for (GameObject obj : objects) {
            if (obj.getRow() == row && obj.getCol() == col) {
                return true;
            }
        }
        return false;
    }

    public void draw() { 
        String[][] grid = new String[GameMgr.GRID_HEIGHT*2+1][GameMgr.GRID_WIDTH*5+1];
        for(int i=0;i<GameMgr.GRID_HEIGHT*2;i=i+2)
        {
            for(int j =0; j<GameMgr.GRID_WIDTH*5+1;j++)
            {
                grid[i][j]="-";
            }
            for(int j =0; j<GameMgr.GRID_WIDTH*5;j=j+5)
            {
                grid[i+1][j]="|";
                for(int a =1; a<5;a++)
                {
                    grid[i+1][j+a]=" ";
                }

            }
            grid[i+1][50]="|";
        }
        for(int i =0; i<GameMgr.GRID_WIDTH*5+1;i++)
        {
            grid[GameMgr.GRID_HEIGHT*2][i]="-";
        }
         for (int i=0;i<objects.size();i++) {
            GameObject object =objects.get(i);
            if(grid[object.getRow()*2+1] [object.getCol()*5+1].equals(" "))
            {
                place(grid, object.getCol()*5+1, object.getRow()*2+1, object.getSymbol());
            }
            else
            {
                place(grid, object.getCol()*5+3, object.getRow()*2+1, object.getSymbol());
            }
            
        }

        for(int i =0;i<GameMgr.GRID_HEIGHT*2+1;i++)
        {
            for(int j =0; j<GameMgr.GRID_WIDTH*5+1;j++)
            {
                System.out.print(grid[i][j]);
            }
            System.out.println();
        }
        System.out.println("Health: " + this.getHero().getHealth()+" Score: " + this.getHero().getScore());
    }

    private static void place(String[][] grid, int x, int y, char c) {
        if (y >= 0 && y < grid.length && x >= 0 && x < grid[0].length) {
            grid[y][x] = turnPretty(c);
            grid[y][x+1]="";
        }
    }

    public static String turnPretty(char c) {
        if (c == 'P') return "aa";
        else if (c == 'R') return "rr";
        else if (c == 'C') return "cc";
        else if (c == 'H') return "hh";
        else if (c == 'S') return "ss";
        return Character.toString(c);
    }

    public void update() {

        for(int i=0;i<objects.size();i++)
        {
            objects.get(i).setRowColHero(this.getHero());
            objects.get(i).move();
        }
        
        this.spawnGameObject();
        this.checkAndHandleCollisions();
        this.removeQueuedObjects();
    }

    public void checkAndHandleCollisions() {
        for(int i =0;i<objects.size();i++)
        {
            GameObject object = objects.get(i);
            for(int j =i;j<objects.size();j++)
            {
                GameObject object2 = objects.get(j);
                if(!object.equals(object2)&&object.getCol()==object2.getCol()&&object.getRow()==object2.getRow())
                {
                    if(object.getSymbol()=='P')
                    {
                        if(object2.getSymbol()=='R')
                        {
                            this.getHero().takeDamage(object2.getDamage());
                        }

                        else if(object2.getSymbol()=='C')
                        {
                            this.getHero().takeDamage(object2.getDamage());
                        }

                        else if(object2.getSymbol()=='H')
                        {
                            this.getHero().addHealth(object2.getBonus());
                            System.out.println("Health picked");
                        }

                        else if(object2.getSymbol()=='S')
                        {
                            this.getHero().increaseScore(object2.getBonus());
                            System.out.println("Score picked");
                        }
                    }

                    object.handleCollision(object2);//sıkıntı
                }
            }
        }  
    }

    public void removeQueuedObjects() {
        for (GameObject obj : queuedObjectsForRemoval) {
            this.objects.remove(obj);
        }
        queuedObjectsForRemoval.clear();
    }
}