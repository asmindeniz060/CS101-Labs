/*Credit Card Application Evaluator
*A program that evaluates a person's eligiblity
*The applicant's age (an integer value).
*The applicant's annual income (a double value).
*The applicant's credit score (an integer value).
*The applicant's number of existing credit cards (an integer value).
*The applicant's monthly rent/mortgage payment (a double value).
 */


import java.util.Scanner;

public class Lab03_Q2 {
    public static void main(String[] args) {
        
        Scanner Input = new Scanner(System.in);

    //Applicator's age
    System.out.print("Enter the applicant's age: ");
    int age = Input.nextInt();

    //Applicator's income
    System.out.print("Enter the applicant's annual income: ");
    double income = Input.nextDouble();

    //Applicant's credit score
    System.out.print("Enter the applicant's credit score: ");
    int creditScore = Input.nextInt();

    //Applicant's number of existing credit cards
    System.out.print("Enter the number of existing credit cards: ");
    int creditCards = Input.nextInt();

    //Applicant's monthly rent/mortgage payment
    System.out.print("Enter the number of existing mortage: ");
    double mortagePayment = Input.nextDouble();

    //input close
    Input.close();

    //variables
    int eligiblityScore = 100;
    int annualIncomePoints = (int) (income / 10000 * 5);

    //extra points based on age
    if (25 >= age && 18 <= age)
    {
        eligiblityScore = eligiblityScore + 10;
    }
    
    else if (35 >= age && 26 <= age)
    {
        eligiblityScore = eligiblityScore + 20;
    }

    else if (50 >= age && 36 <= age)
    {
        eligiblityScore = eligiblityScore +25;
    }

    else if (65 >= age && 51 <= age)
    {
        eligiblityScore = eligiblityScore + 15;
    }

    else;

    //extra points based on income
    if( annualIncomePoints >= 200)
    {
        annualIncomePoints = 200;
    }

    else;
    
    eligiblityScore = annualIncomePoints + eligiblityScore;

    //extra points based on credit score
    if(739>=creditScore && creditScore>=670)
    {
        eligiblityScore = eligiblityScore + 100;
    }
   
    else if(669>=creditScore && creditScore>=580)
    {
        eligiblityScore = eligiblityScore + 50;
    }

    else if(799>=creditScore && creditScore>=740)
    {
        eligiblityScore = eligiblityScore + 150;
    }

    else if(850>=creditScore && creditScore>=800)
    {
        eligiblityScore = eligiblityScore + 200;
    }
    else;

    //credit card effect to the point
    eligiblityScore = eligiblityScore - (creditCards * 10);

    //monthly payment rent mortage
    int deduction = (int)(mortagePayment / 500 * 5);

    //eligibility score
    eligiblityScore = eligiblityScore - deduction;

    //print eligibility score
    System.out.println("Total eligibility score: " + eligiblityScore);


    //decide if you want to give this person credit payment
    if(age < 18 || income < 15000 || creditScore  < 580 || creditCards > 5 || eligiblityScore < 250)
    {
        System.out.println( "The applicant is not approved for the credit card. Reason:" );
    }

    else
    {
        System.out.println("The applicant is approved for the credit card.");
    }

    //give the reason if not approved
    if(age < 18)
    {
        System.out.println("Age is below 18. ");
    }

    else;

    if(income < 15000)
    {
        System.out.println("Annual income is below $15000. ");
    }

    else;

    if(creditScore  < 580)
    {
        System.out.println("Credit score is below 580.");
    }

    else;

    if(creditCards > 5)
    {
        System.out.println("Number of existing credit cards exceeds 5." );
    }

    else;

    if(eligiblityScore < 250)
    {
        System.out.println("Total eligibility score is below 250 points. ");
    }

    else;
    
    }
    
}
