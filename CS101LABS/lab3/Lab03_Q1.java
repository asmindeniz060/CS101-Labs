/* Student Grade Evaluation System
*A program that calculates student's overall score by
* Using constants as coefficent 
* Asking the user their notes to calculate 
*The average is
*calculated using a weighted formula where the midterm contributes 40% and the final exam contributes
*60% to the overall grade. 
*/
/*Asmin Deniz Kılıçoğlu 
* 06.10.2025
*/


import java.util.Scanner;

public class Lab03_Q1 {
    public static void main(String[] args) {   
   
    //Open input
    Scanner gradeInput = new Scanner(System.in);
    
    //Ask the user their midterm score
    System.out.print("Enter your midterm score: ");
    double midtermScore = gradeInput.nextDouble();

    //Ask the user their final exam score
    System.out.print("Enter your final exam score: ");
    double finalScore = gradeInput.nextDouble();

    //Scanner close
    gradeInput.close();

    //Constants
    final double MIDTERM_WEIGHT = 0.40 ;
    final double FINAL_WEIGHT = 0.60 ;

    //calculate the average
    double average = finalScore * FINAL_WEIGHT + midtermScore * MIDTERM_WEIGHT;

    //print out the average
    System.out.printf("%17s %4.2f%n", "Your average is: " , average );

    //Determine the letter grade
    String letterGrade;

    if ( average < 50 || finalScore < 50 ) 
    {   
        letterGrade = "FF";
    }  

    else if (90 > average && average >= 85)
    {   
        letterGrade = "BA";
    }

    else if (85 > average && average >= 80)
    {    
        letterGrade = "BB"; 
    }

    else if (80 > average && average >= 75)
    {   
        letterGrade = "CB";
    }

    else if (75 > average && average >= 70)
    {   
        letterGrade = "CC";
    }

    else if (70 > average && average >= 60)
    {   
        letterGrade = "DC";
    }

    else if (60 > average && average >= 50)
    {   
        letterGrade = "DD";  
    } 
     
    else 
    { 
        letterGrade = "AA";
    }
    
    //Print out the letter grade
    System.out.println( "Your letter grade is: " + letterGrade );

    if (letterGrade == "FF" )
    {
        System.out.println("You failed the course due to insufficient final exam score.");
    }

    else
    {
        System.out.println("You passed the course successfully. Congratulations!");
    }

    
    
    }




    }


