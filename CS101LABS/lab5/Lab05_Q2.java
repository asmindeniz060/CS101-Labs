/*A program that have 3 options to execute for the user
*That are making a line caesear ciphed
*Making a line atbash ciphed
*Reversing a line
*To make these operations new methods implemented for each one
*Also helper methods that makes it easier to implement the operational methods
*/
/*Asmin Deniz Kılıçoğlu
* 03.11.2025
*/

import java.util.Scanner;

public class Lab05_Q2 {

    //Helper methods
    
    //Checks if a character is lowercase
      public static boolean isLowerCase(char ch){
        int ascii = (int) ch;

        if(96 < ascii && ascii < 123 )
        {
            return true;
        }
        return false;
    }

    //Checks if a character is a letter
    public static boolean isLetter(char ch){ 
        int ascii = (int) ch;
        if((64 < ascii && ascii < 91) || (96 < ascii && ascii < 123))
        {
            return true;
        }
        return false;
    }

    //This method takes a String, an integer shift value, and a boolean  encode. If  encode  is true, the text should be encrypted. If false,
    //it should be decrypted. The cipher affects both uppercase and lowercase letters but leaves all other characters (numbers, punctuation, 
    //spaces) unchanged.
    public static String caesarCipher(String  text,  int  shift,  boolean encode)
    {
        StringBuilder caeasarCisphed = new StringBuilder();
        shift = shift % 26;
    
        for(int i = 0; i < text.length(); i++)
        {
            char ch = text.charAt(i);
            int ascii = (int)ch;
            if(isLetter(ch))
            {
                if(encode)
                {
                    if(isLowerCase(ch))
                    {
                        if(ascii + shift > 122)
                        {
                            ascii = ascii + shift - 26;
                        }
                        else
                        {
                            ascii = ascii + shift;
                        }
                    }

                    else
                    {
                        if(ascii + shift > 90)
                        {
                            ascii = ascii + shift - 26;
                        }
                        else
                        {
                            ascii = ascii + shift;
                        }
                    }
                }
                
                else
                {
                    if(isLowerCase(ch))
                    {
                        if(ascii - shift < 97)
                        {
                            ascii = ascii - shift + 26;
                        }
                        else
                        {
                            ascii = ascii - shift;
                        }
                    }

                    else
                    {
                        if(ascii - shift < 65)
                        {
                            ascii = ascii - shift + 26;
                        }
                        else
                        {
                            ascii = ascii - shift;
                        }
                    }
                }
            }
            ch = (char)ascii;
            caeasarCisphed.append(ch);
        }  
        return caeasarCisphed.toString();
    }
    
    //This method implements the Atbash cipher. This implementation preserves the 
    //case of letters and leave non-alphabetic characters unchanged.
    public static String atbashCipher(String text)
    {
        for(int i = 0; i < text.length(); i++)
        {
            char ch = text.charAt(i);
            int ascii = (int)ch;

            if(isLetter(ch) && isLowerCase(ch))
            {
                ascii = (int)'a' + (int)'z'- ascii;
            }

            else if(isLetter(ch))
            {
                ascii = (int)'A' + (int)'Z'- ascii;
            }
            
            ch = (char) ascii;
            text = text.substring(0, i) + String.valueOf(ch) + text.substring(i+1);
        }

    return text;
    }

    //This should takes a string as input and return a new string with all the characters in reverse order.
    public static String reverseText(String text)
    {
        StringBuilder stringReverse = new StringBuilder();
        for(int i = 0; i < text.length(); i++)
        {
            char ch = text.charAt(text.length()-1-i);
            stringReverse.append(ch);
        }
        return stringReverse.toString();

    } 

    //Prints the operations for the users and gets input from them
     public static void main(String[] args)
     {
        Scanner input = new Scanner(System.in);
        int chosenOperation;
        do
        {
            System.out.println("=== Cipher Toolkit ===\n" + "1) Caesar Cipher\n" + "2) Atbash Cipher\n" + "3) Reverse Text\n" + 
                "4) Exit\n" + "Choose an option (1-4): ");

            chosenOperation = input.nextInt();
            input.nextLine();

            if(chosenOperation == 1)
            {
                boolean encode;
                System.out.println("Enter text: ");
                String toBeCeasearCiphed = input.nextLine();
                System.out.println("Enter shift amount (1-25): ");
                int shift = input.nextInt();
                input.nextLine();
                System.out.println("Type 'e' to encode or 'd' to decode: ");
                String eOrD = input.next();

                if(eOrD.equals("e"))
                {
                    encode = true;
                }

                else
                {
                    encode = false;
                }

                System.out.println("Result: " + caesarCipher(toBeCeasearCiphed, shift, encode));
            }

            else if(chosenOperation == 2)
            {
                System.out.println("Enter text: ");
                String toBeAtbashCiphed = input.nextLine();
                System.out.println("Result: " + atbashCipher(toBeAtbashCiphed));
            }

            else if(chosenOperation == 3)
            {
                System.out.println("Enter text: ");
                String toBeReversed = input.nextLine();
                System.out.println("Result: " + reverseText(toBeReversed));
            }
        }while(chosenOperation!=4);
   
        System.out.println("Exiting the program. Goodbye!");
        input.close();
     }
}