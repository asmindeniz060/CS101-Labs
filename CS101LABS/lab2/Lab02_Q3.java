/* A program that prints out the student information by 
*getting the information from the user
*/
/*Asmin Deniz Kılıçoğlu
* 04.10.2025
*/

import java.util.Scanner;

public class Lab02_Q3 {
    public static void main(String[] args) {

        //Open scanner
        Scanner input = new Scanner(System.in);

        //Want student information from the user
        System.out.print("Enter student information: ");
        String information = input.nextLine();
        String trimmed = information.trim();

        //close input
        input.close();

        //Information
        String name = trimmed.substring(0,4);
        String surname =  trimmed.substring(6,9);
        String department = trimmed.substring(13, 17);
        String school = trimmed.substring(19, 26);
        String hour = trimmed.substring(29, 31);
        String minute = trimmed.substring(32, 34);

        //Print out the student information
        System.out.printf("%s %s registered to %s %s at %s past %s. " , name, surname, school, department, minute, hour);           
    }
    
}
