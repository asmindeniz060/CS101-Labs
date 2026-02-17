/*A program that detects palindromes
*gives a warning to the user if the input is invalid
*user enters 0 to quit
/*Asmin Deniz Kılıçoğlu 
* 06.10.2025
*/ 


package lab4;
import java.util.Scanner;

public class Lab04_Q2 {
    public static void main(String[] args) {
        //Open reader
        Scanner reader = new Scanner( System.in);

        //initialize variables
        int theNumber ;
        boolean palindrome= true;

        //check if the number if valid if so check if it is an palindrom using charat
        do{
            System.out.print("Enter a positive integer (0 to quit):");
            theNumber = reader.nextInt();

            while ( theNumber < 0 )
        {
            System.out.println("Only positive integers are allowed.");
            System.out.print("Enter a positive integer (0 to quit):");
            theNumber = reader.nextInt();
        }

        if (theNumber!=0)
        {
            String number = String.valueOf(theNumber);
            int length = number.length();
            
            for(int i = 0;i<length/2;i++){
                 if(number.charAt(length - i - 1) == number.charAt(i))
                {
                    palindrome = true;
                }

                else
                {
                    palindrome = false;
                }

                  if(palindrome)
                {
                    System.out.println( theNumber +" is a palindrome.");
                }
                else
                {
                    System.out.println(theNumber + " is not a palindrome.");
                }
            }
        }
        
        }while(theNumber!=0);
            System.out.println("Program ended.");
        

        
        }
       
            


       

      

        

    }
    

