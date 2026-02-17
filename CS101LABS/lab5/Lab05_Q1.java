/*A program that have 4 options to execute for the user
*That are checking if a line is a palindrome
*Checking two  word if their anagrams
*Counts the word in a line
*Slugifys a line
*To make these operations new methods implemented for each one
*Also a toolkit of methods that makes it easier to implement the operational methods
*/
/*Asmin Deniz Kılıçoğlu
* 03.11.2025
*/


import java.util.Scanner;

public class Lab05_Q1 {
   
    //Helper methods to implement operaitonal methods

    //This method converts an uppercase letter to its lowercase equivalent. If the character is not an uppercase letter, it returns unchanged
    public static char toLower(char ch){
        
        int ascii = (int) ch;

        if(64<ascii && ascii<91 )
        {
            ascii=ascii+32;
        }
        
        char returning = (char)ascii;
        return returning;
    }

    //This method checks if a given character is an alphabet letter (either uppercase from ‘A’ to ‘Z’ or lowercase from ‘a’ to ‘z’).
    //It should return true if it’s a letter and false otherwise. 
    public static boolean isLetter(char ch){ 
        int ascii = (int) ch;
        if((64<ascii && ascii<91) || (96<ascii && ascii<123))
        {
            return true;
        }
        return false;
    }

    //This  method returns true if the character is a digit from ‘0’ to ‘9’, and false otherwise.
    public static boolean isDigit(char ch){
        int ascii = (int) ch;
        if(ascii>47 && ascii<58){
            return true;
        }
        return false;
    }
    
    //This method checks for whitespace characters. It returns true if the character is a space (’ ‘), a tab (’\t’), or a newline (‘\n’). 
    //Otherwise,  it should return  false.
    public static boolean isWhiteSpace(char ch){
        int ascii = (int) ch;
        if(ascii == 10|| ascii == 32 || ascii == 9){
            return true;
        }
        return false;
    }


   //String Analysis

   //This method checks if a line if is palindrome. It's case insensitive and does not pay attention to the whitespaces
    public static boolean isPalindrome(String str)
    {
        str = str.trim();
        str = str.replaceAll("\\s","");
        for(int i=0 ; i<str.length() / 2; i++ )
        {
            char ch1 = str.charAt(i);
            char ch2 = str.charAt(str.length()-i-1);
            ch1 = toLower(ch1);
            ch2 = toLower(ch2);
            
            if(ch1!=ch2){
                return false;
            }
        }
        return true;
        
    }
    
    //This method checks if two input strings are anagrams. The check is case-insensitive.
    //Only  takes  words  into  account while checking whether the two strings are anagrams.
    public static boolean areAnagrams(String str1, String str2)
    {
        String str1wiped = "";
        for(int i = 0; i < str1.length(); i++)
        {
            char ch = str1.charAt(i);
            
            if (isLetter(ch)) {
                char lower = toLower(ch);
                str1wiped = str1wiped + lower;
            }
        }
        String str2wiped = "";
        for(int i = 0; i < str2.length(); i++)
        {
            char ch = str2.charAt(i);
            if (isLetter(ch)) {
                char lower = toLower(ch);
                str2wiped = str2wiped + lower;
            }
        }

        for (int i = 0; i<str1wiped.length(); i++)
        {
            char ch = str1wiped.charAt(i);
            if(str1wiped.contains(String.valueOf(ch))){
                int index = str2wiped.indexOf(ch);
                str2wiped = str2wiped.substring(0,index) + str2wiped.substring(index+1);
            }
        }
       if(str2wiped.equals(""))
            {
                return true;
            }

            else
            {
                return false;
            }
            
    }

    //The method counts the number of words in a given string.
    public static int wordCount(String str1)
    {
        int count = 0;
        for(int i=0; i<str1.length(); i++){
            if (!isWhiteSpace(str1.charAt(i))){
                count++;

                while(!isWhiteSpace(str1.charAt(i)) && i<str1.length()-1)
                {
                    i++;
                }
            }
            
        }
        return count;
    } 
    
    public static String slugify(String str1)
    {
       
        StringBuilder stringSlug = new StringBuilder();
        for(int i = 0; i<str1.length(); i++)
        {
            char ch = str1.charAt(i);
            ch=toLower(ch);
            boolean isDigit=isDigit(ch);
            boolean isLetter=isLetter(ch);
            boolean isWhiteSpace=isWhiteSpace(ch);
    
            if(isLetter||isDigit){
                stringSlug.append(ch);
            }
            else if (isWhiteSpace) {
                stringSlug.append('-');
            }
            
        }
        return stringSlug.toString();
    }

    //Prints the operations for the users and gets input from them
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int chosenOperation;
            do
            {
                 System.out.print("=== Text Toolkit ===\n" + "1) Check Palindrome\n" + "2) Check Anagrams\n" + "3) Word Count\n" +
                "4) Slugify\n" + "5) Exit\n" + "Select an option (1-5):");
                
                chosenOperation = input.nextInt();
                input.nextLine();
                    if( chosenOperation == 1)
                {
                    System.out.print("Enter text to check for palindrome: ");
                    String isItPalindrome = input.nextLine();
                    boolean isPalindrome=isPalindrome(isItPalindrome);
                    if(isPalindrome){
                        System.out.printf("\"%s\" is a palindrome%n", isItPalindrome);
                    }
                    else
                    {
                        System.out.printf("\"%s\" is not a palindrome%n", isItPalindrome);
                    }
                }

                else if (chosenOperation == 2)
                {
                    System.out.println("Enter first string: ");
                    String str1 = input.next();
                    
                    System.out.println("Enter second string: ");
                    String str2 = input.next();
                    boolean areAnagrams = areAnagrams(str1, str2);

                    if( areAnagrams)
                    {
                        System.out.printf("\"%s\" and \"%s\"  are anagrams%n", str1 , str2);
                    }
                    else
                    {
                        System.out.printf("\"%s\" and \"%s\"  are not anagrams%n", str1 , str2);
                    }
                }
                
                else if(chosenOperation == 3)
                {
                    System.out.println("Enter text to count words: ");
                    String countWords = input.nextLine();
                    System.out.printf("Word count: %d%n" , wordCount(countWords));
                }

                else if (chosenOperation == 4)
                {
                    System.out.println("Enter text to slugify: ");
                    String toBeSlugged = input.nextLine();
                    System.out.println("Slug: " + slugify(toBeSlugged));
                }

            }while(chosenOperation!=5);
            
                System.out.println("Goodbye!");
            
            input.close();
    }
}

    

    

