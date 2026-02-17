/*A program that calculates the weights of two certain objects at different heights by
*Asking the user mass of the objects
*Calculating the objects weight at 0km altitude
*Calculating the objects weight at 100km altitude
*Calculating the objects weight at 100km altitude
*Calculating the objects weight at 1000km altitude
*/
/*Asmin Deniz Kılıçoğlu
* 04.10.2025
*/

import java.util.Scanner;

public class Lab02_Q2 {
    public static void main(String[] args) {

    //Open input
    Scanner input = new Scanner(System.in);

    //How much does the first object weight?
    System.out.print( "Enter the mass of the first object (kg): ");
    double firstObject = input.nextDouble();

    //How much does the first object weight?
    System.out.print( "Enter the mass of the second object (kg): ");
    double secondObject = input.nextDouble();

    //Close input
    input.close();

    //Constants
    final double G0 = 9.80665;
    final double G10 =  9.77594;
    final double G100 = 9.5059;
    final double G1000 = 7.32628;

    //Variables
    double g0WeightFirst = G0 * firstObject;
    double g10WeightFirst = G10 * firstObject;
    double g100WeightFirst = G100 * firstObject;
    double g1000WeightFirst = G1000 * firstObject;

    double g0WeightSecond = G0 * secondObject;
    double g10WeightSecond = G10 * secondObject;
    double g100WeightSecond = G100 * secondObject;
    double g1000WeightSecond = G1000 * secondObject;

    //Print out the info in an organized way
    System.out.printf("%51s %15s %15s %15s%n","0km" , "10km" , "100km" , "1000km" );
    System.out.printf("%35s %15.1f %15.1f %15.1f %15.1f%n","OBJECT ONE ( " + firstObject + "kg)" ,
    g0WeightFirst, g10WeightFirst, g100WeightFirst, g1000WeightFirst );
    System.out.printf("%35s %15.1f %15.1f %15.1f %15.1f%n","OBJECT TWO (" + secondObject + "kg)" ,
    g0WeightSecond, g10WeightSecond, g100WeightSecond, g1000WeightSecond );     
    }   
}
