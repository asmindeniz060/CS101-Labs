/*
* A program that helps users calculate a certain cone's radius and surface area by:
* Asking the user cone's height
* Asking the users cone's volume
*/
/*Asmin Deniz Kılıçoğlu
* 4.10.2025
*/

import java.util.Scanner;

public class Lab02_Q1 {
    public static void main(String[] args) {

        //Open input
        Scanner input = new Scanner(System.in);

        //Ask the user cone's volume
        System.out.print( "Enter the volume of the cone: ");
        double volume = input.nextDouble();

        //Ask the user cone's height
        System.out.print( "Enter the height of the cone: ");
        double height = input.nextDouble();

        //Close input
        input.close();

        //Variables
            //Calculate the radius of the cone
            double radius = Math.sqrt(3 * volume / (Math.PI * height));

            //Calculate the surface of the cone
            double surface = Math.PI * radius * ( radius + Math.sqrt( Math.pow(radius, 2) + Math.pow(height, 2)));

        //Print out the radius and the surface of the cone
        System.out.printf("%-40s %15.1f%n", "The radius of the cone is: " , radius);
        System.out.printf("%-40s %15.1f%n", "The surface area of the cone is: " , surface);
    }

    
}