
import java.util.Scanner;

public class Q31_loan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Age : ");
        int age = sc.nextInt();
        if(age>=21)
        {
            System.out.println("Your age criteriya is eligibal");
                System.out.println("Enter your Salary");
                Double salary = sc.nextDouble();
                 if(salary>=25000)
                 {
                    System.out.println("Your Income is fullfile");
                      System.out.println("Enter your creadit Score");
                      int score=sc.nextInt();
                      if(score>=700)
                      {
                        System.out.println("Congratulation you are eligibale for loan");
                        System.out.print("Enter your Loan Amount: ");
                        Double amount = sc.nextDouble();
                        if(amount > 0)
{
    if(amount <= 100000)
    {
        System.out.println("Interest Rate: 5%");
        double interest = amount * 0.05;
        System.out.println("Total Amount: " + (amount + interest));
    }
    else if(amount <= 500000)
    {
        System.out.println("Interest Rate: 4%");
        double interest = amount * 0.04;
        System.out.println("Total Amount: " + (amount + interest));
    }
    else
    {
        System.out.println("Interest Rate: 3%");
        double interest = amount * 0.03;
        System.out.println("Total Amount: " + (amount + interest));
    }
}
else
{
    System.out.println("Invalid Loan Amount");
}
                      }
                      else 
                      {
                        System.out.println("Your Creadit Score is very low Sorry!");
                      }
                 }
                 else 
                 {
                    System.out.println("Your Income is  Very low");
                 }
        }
        else 
        {
          System.out.println("Your age is not valid");
   
        }
    }
}
