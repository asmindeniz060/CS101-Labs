/*A program that makes theatre viewers sit as far as possible
*if the group size is not correct it gives an error
*if the column is not correct it gives an error
*/
/*Asmin Deniz Kılıçoğlu
 * 19.11.2025
 */
import java.util.Scanner;

public class Lab06_Q1 {

    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = in.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = in.nextInt();
        System.out.print("Enter the groups for " + rows + " rows and " + columns+  " columns: ");
        in.nextLine();

        String numbersUserGives = in.nextLine();
        boolean columnTrue = true;//for checking the inputs
        int maxNum = 0;//if the given input has column error to save that number
        int rowC=0;//given input's error row
        int gap = 0;//gap itself
        int rem = 0;//remainder of the gap
        int whileNum = 0;//to use in while loop tracking the grid

        numbersUserGives = numbersUserGives.replaceAll(" ", "");

        //Divide the string to get the numbers using split
        String eachRowPerson [] = numbersUserGives.split( ",");//getting ints as strings


        char theatre [][] = new char[rows][columns];
        //initializing theatre as empty at first
        for(int i= 0; i<rows; i++)
        {
            for(int j=0; j<columns; j++)
            {
                theatre[i][j]= '-';
            }
        }
        
        int eachRowInt [] = new int[eachRowPerson.length];//making the string  of int arrays to a real int array
        for(int i = 0; i<eachRowPerson.length; i++)
        {
           eachRowInt [i] = Integer.valueOf(eachRowPerson[i]);
        }

        for(int i = 0; i<eachRowInt.length; i++)//to check if it exceeds at some point
        {
           if(columns<eachRowInt[i]) 
           {
            columnTrue = false;
            maxNum=eachRowInt[i];
           }
           rowC++;
        }

        if( eachRowInt.length != rows)//if the input is valid number of groups
        {
            System.out.println("Error: expected " + rows+ " group sizes but got " + eachRowInt.length+".");
        }

        else if(!columnTrue)
        {
            System.out.println("Error: group size " + maxNum+ " exceeds columns " + columns+ " in row "+ rowC + ".");//contenti tek tek check et yani boolean yapsan daha iyi sanki bir bak bakalım
        }

        //if its all alright then start filling the two dimensional array if else by using the given equation 
        else{
            for(int i = 0; i< eachRowInt.length; i++)
        {
            int k = eachRowInt[i];

            if(k>1)
            {
                gap = (columns-1 )/ (k-1); 
                rem = (columns-1 )%(k-1); 
            }

            whileNum=0;
            while(whileNum<columns&&k>0)
            {
                
                if(rem>0)//till remainder ends we will use gap+1
                {
                    theatre[i] [whileNum] = 'x';
                    whileNum = whileNum+  gap+1;
                    rem--;
                }
                else//then we are using gap
                {
                    theatre[i][whileNum] ='x';
                    whileNum= whileNum+gap;
                }
                k--;
            }
        }
        //printing out the contents of our array
        for(int i = 0; i<rows; i++)
        {
            
            for(int z = 0; z<columns; z++)
            {
                System.out.print(theatre[i][z]);
            }
            System.out.println();
            
        }
        }
    }
}
