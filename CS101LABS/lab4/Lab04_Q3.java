/*A battleship game that is simplified version of the real game 
*prints out the game statistics at the end
*Ships are randomly generated
*Ships are located as 1 
*/
/*Asmin Deniz Kılıçoğlu 
* 06.10.2025
*/ 
package lab4;
import java.util.Random;
import java.util.Scanner;
public class Lab04_Q3 {
    public static void main(String[] args) {
    //open random and scanner methods
    Random random = new Random();
    Scanner scanner = new Scanner(System.in);

    //initialize variable that we will use
    int i = 1;
    int  placeOfTheShips;
    int correctShip = 0;
    int guessNumber = 0;
    int playerNumber = 1;
    int guessedRow;
    int guessedColumn;
    int roundNumber=0;
    int player1Points = 0;
    int player2Points = 0;
    int player3Points = 0;
    String gridNumber = "0000000000000000000000000";

    //print out the game starters
    System.out.println("Welcome to Battleship! \nThe grid is 5x5. There are 5 hidden ships.\n\n" );
    String grid = "~ ~ ~ ~ ~\n~ ~ ~ ~ ~\n~ ~ ~ ~ ~\n~ ~ ~ ~ ~\n~ ~ ~ ~ ~";
     
    //Battleship random ship generator
    while(i <= 5)
    {
        placeOfTheShips = random.nextInt(25);
        
        //round number prints once in 3
        if(gridNumber.charAt(placeOfTheShips) == '0')
        {
            gridNumber = gridNumber.substring(0, placeOfTheShips) + "1" + gridNumber.substring(placeOfTheShips+1);
            i++;
        }
        else{}
        
    }
    
    //until all of the ships are found
    while(correctShip < 5)
    {
        roundNumber = guessNumber / 3 +1;
        if(playerNumber==1)
        {
            System.out.println("###### Round #" + roundNumber );
        }

        System.out.println("## Player" + playerNumber + " ## \nPrevious Grid:\n" + grid );

        if( playerNumber != 3)
        {
            playerNumber++;
        }

        else
        {
            playerNumber = 1;
        }

        //player guesses
        System.out.print("Guess row:");
        guessedRow = scanner.nextInt();
        System.out.print("Guess column:");
        guessedColumn = scanner.nextInt();
        
        while( guessedColumn > 4 || guessedRow > 4)
        {
            System.out.println("Invalid guess. Try again. ");
            System.out.print("Guess row:");
            guessedRow = scanner.nextInt();
            System.out.print("Guess column:");
            guessedColumn = scanner.nextInt();
        }

        //calculating index of the guessed place on number grid and also wave grid
        int numberGrid = (guessedRow) * 5 + guessedColumn;
        guessNumber++;
        int changeChar = (guessedRow) * 10 + 2 * guessedColumn;

        //check if it's a hit or a miss
        if( grid.charAt(changeChar) == '~')
        {
            if( gridNumber.charAt(numberGrid) == '1')
            {
                grid = grid.substring(0,changeChar) + "X" + grid.substring(changeChar+1);
                System.out.println("Hit!"); 

                //add point
                if( playerNumber==1)
                {
                    player1Points++;
                }
                else if ( playerNumber==2)
                {
                    player2Points++;
                }
                else
                {
                    player3Points++;
                }

                correctShip++;
            }

            else
            {
                grid = grid.substring(0,changeChar) + "O" + grid.substring(changeChar+1);
                System.out.println("Miss!");
            }

            System.out.println("Current Grid:\n" + grid );
        }

        else if( grid.charAt(changeChar) == 'X' )
        {
            System.out.println("Already hit this ship!");
        }

        else 
        {
            System.out.println("Already guessed here!");
        }
        
        }
        //close scanner
        scanner.close();

        //game finish info
        System.out.printf(" ********************* \nGame finished! \nTotal rounds played: %d \nTotal guesses: %d \nPlayer1 score: %d ships found \n" +
        "Player2 score: %d ships found \nPlayer3 score: %d ships found %n", roundNumber, guessNumber, player1Points, player2Points, player3Points );
    
        //print out the winner
        if(player1Points > player2Points && player1Points > player3Points)
        {
            System.out.println("Winner: Player1 ");
        }

        else if (player2Points > player1Points && player2Points > player3Points)
        {
            System.out.println("Winner: Player2 "); 
        }

        else
        {
            System.out.println("Winner: Player3 "); 
        }
        
    
     
    
}
}
