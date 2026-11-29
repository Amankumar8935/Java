import java.util.Scanner;

public class Q29_ATM {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int balance = 10000;
        int correctPin = 2563;

        System.out.println("Enter Withdrawal Amount:");
        int amount = sc.nextInt();

        if(amount <= 0)
        {
            System.out.println("Invalid Amount");
        }
        else
        {
            System.out.println("Enter Your PIN:");
            int pin = sc.nextInt();

            if(pin == correctPin)
            {
                if(amount <= balance)
                {
                    balance = balance - amount;

                    System.out.println("Withdrawal Successful");
                    System.out.println("Withdrawn Amount: " + amount);
                    System.out.println("Remaining Balance: " + balance);
                }
                else
                {
                    System.out.println("Insufficient Balance");
                }
            }
            else
            {
                System.out.println("Incorrect PIN");
            }
        }

        sc.close();
    }
}
