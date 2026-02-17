/*A simple library management system
 * users can log in with their password and username
 * the user can store a list of members
 * user can store list of books in the library
 * user can logout
 */
import java.util.Scanner;

public class Lab03_Q3{
    public static void main(String[] args) {

    //Open scanner
    Scanner input = new Scanner(System.in);

    //Defining username and password as constant strings
    final String USERNAME = "librarian";
    final String PASSWORD = "books2024";

    //Defining booleans to decide if we will let the user in    
    boolean usernameCorrect;
    boolean passwordCorrect;

    //Making a member list and adding the previous members
    String memberList = "JohnSmith, EmilyDavis, ZeynepDemir, ";

    //Making a book list and adding previous books with their isbns
    String book1 = "JavaProgramming";
    int book1isbn = 9781;
    String book2 = "DataStructures";
    int book2isbn = 9782;
    
    //Asking the username
    System.out.print("Enter your username:" );
    String inputUsername = input.next();
    usernameCorrect = inputUsername.equals(USERNAME);
    
    //Username is wrong bye bye
    if ( !usernameCorrect){
        System.out.print("Username not found! Goodbye!");
    }

    //Username is correct program continues running
    else
    {
        //Asking the password
        System.out.print( "Enter your password:");
        String inputPassword = input.next();
        passwordCorrect = inputPassword.equals(PASSWORD);

        //Password is wrong bye bye
        if( !passwordCorrect)
        {
            System.out.print("Incorrect password! Goodbye! ");
        }

        //Password is correct program continues running
        else
        {
            //Display the options and let the user choose
            System.out.print("1- Add member \n2- Delete member \n3- Add book \n4- Delete book \n5- Logout \nSelect an operation: ");
            int chosenDisplay = input.nextInt();

            //Deciding which operation to display by user's choice 
            if( chosenDisplay == 1)
            {
                //Add member name
                System.out.println("-- Add Member -- ");
                System.out.print("Enter member name:");
                String newMember = input.next();

                //Input is in the list
                if( memberList.contains(newMember))
                {
                    System.out.println("This member is already in your list!"); 
                }

                //Input is not in the list so add it
                else
                {
                    memberList += newMember + ", ";
                    System.out.printf("New member %s is added!%n", newMember);
                }
                System.out.print("Your members: (" + memberList + ")");  
               
            }

            //Delete member name
            else if( chosenDisplay == 2)
            {
                System.out.println("-- Delete Member --");
                System.out.println("Enter member name which you want to delete: ");
                String deleteMember = input.next();
                
                //Input is in the list so delet it
                if (memberList.contains(deleteMember))
                {
                    System.out.printf("%s is deleted successfully from members!%n" , deleteMember);
                    if ( deleteMember.equals("JohnSmith") )
                    {
                        memberList = memberList.replace("JohnSmith, ", "");
                    }

                    else if ( deleteMember.equals("EmilyDavis") )
                    {
                        memberList = memberList.replace("EmilyDavis, ", ""); 
                    }

                    else if ( deleteMember.equals("ZeynepDemir") )
                    {
                        memberList = memberList.replace("ZeynepDemir, ", "");  
                    }
                    
                    else;

                    
            }
                //Input is not on the list inform the user
                else 
                {
                    System.out.printf("You don't have any member whose name is %s!%n" , deleteMember );
                    
                }
                System.out.print("Your members: (" + memberList + ")");      
            }

            //Add book to the list
            else if( chosenDisplay == 3)
            {
                System.out.println("-- Add Book --");
                System.out.print("Enter book name:");
                input.nextLine();
                String newBook = input.nextLine();
                
                //Randomly assign an number for the books isbns
                int isbnnew = (int)(Math.random() * 10000);


                if( isbnnew == book1isbn || isbnnew == book2isbn )
                {
                    //Random number is on the list
                    System.out.printf("There is a book with the ISBN %d, you cannot add a new book with the same ISBN!%n" , isbnnew);
                    System.out.printf("Your books:\nISBN%d:%s ISBN%d:%s%n " , book1isbn, book1, book2isbn, book2);
                }

                else 
                {
                    //Random number is not on the list book gets added
                    System.out.printf("New book with ISBN %d is added!%n" , isbnnew);
                    System.out.printf("Your books:\nISBN%d:%s ISBN%d:%s ISBN%d:%s%n" , book1isbn, book1, book2isbn, book2, isbnnew, newBook);
                }
            }

            
            else if (chosenDisplay == 4)
            { 
                //Delete Book
                System.out.println("-- Delete Book --");
                System.out.print("Enter ISBN which you want to delete: ");
                int deleteIsbn = input.nextInt();

                //Check the isbn and decide if you can remove the book from the list if its not on the list inform the user
                if ( deleteIsbn == book1isbn) 
                {
                    System.out.printf("The book with the ISBN %d deleted successfully!%n", deleteIsbn);
                    System.out.printf("Your books:\nISBN%d:%s%n " , book2isbn, book2);
                }
                else if ( deleteIsbn == book2isbn)
                {
                    System.out.printf("The book with the ISBN %d deleted successfully!%n", deleteIsbn);
                    System.out.printf("Your books:\nISBN%d:%s%n " , book1isbn, book1);
                }

                else
                {
                    System.out.printf("You don't have any book with the ISBN %d! %n", deleteIsbn);
                    System.out.printf("Your books:\nISBN%d:%s ISBN%d:%s%n " , book1isbn, book1, book2isbn, book2);
                }
                
            }

            else if( chosenDisplay == 5)
            {
                //Logging out
                System.out.print("Logged  out successfully!");
            }
            
            else;

            //close input
            input.close();

        }
    }
    


        
   } 
}
