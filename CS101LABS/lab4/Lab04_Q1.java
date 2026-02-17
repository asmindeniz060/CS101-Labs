/*A program thatdraws a triangle with stars by
* getting the height from the user
*/
/*Asmin Deniz Kılıçoğlu 
* 06.10.2025
*/ 
package lab4;
import java.util.Scanner;


public class Lab04_Q1 {
    public static void main(String[] args) {
        //Open reader
        Scanner reader = new Scanner( System.in);

        //ask information about the triangle from the user
        System.out.print("Enter a valid height: ");
        int height = reader.nextInt();
        int i = 1;

        //check the height
        while ( !(height > 0 && height < 30) )
        {
            System.out.println("Invalid input, try again.");
            System.out.print("Enter a valid height: ");
            height = reader.nextInt();
        }

        //make the triangle
        while ( i <= height )
        {
            //space=height-1
            System.out.print( " ".repeat( (height-i)));
            System.out.println( "*".repeat( 2*i-1));
            i++;
            
            
        }
        


        
    }
    
}
