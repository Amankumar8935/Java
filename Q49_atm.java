
import java.util.*;

class Q49_atm
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        double ba = 10000.00;
        int pin = 1234;
        System.out.println("===== ATM MANAGEMENT SYSTEM =====");
        System.out.println("Enter Your ATM PIN");
        int userPin = sc.nextInt();

        if(userPin == pin)
        {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("Press 1 for Check Balance");
            System.out.println("Press 2 for Deposit Money");
            System.out.println("Press 3 for Withdraw Money");
            System.out.println("Press 4 for Change PIN");
            System.out.println("Press 5 for Exit");

            System.out.println("Enter Your Choice");
            int a = sc.nextInt();

            switch(a)
            {
                case 1:
                    System.out.println("Available Balance: " + ba);
                    break;

                case 2:
                    System.out.println("Enter Deposit Amount");
                    double deposit = sc.nextDouble();

                    if(deposit > 0)
                    {
                        ba = ba + deposit;
                        System.out.println("Deposit Successful");
                        System.out.println("Available Balance: " + ba);
                    }
                    else
                    {
                        System.out.println("Invalid Deposit Amount");
                    }
                    break;

                case 3:
                    System.out.println("Enter Withdraw Amount");
                    double withdraw = sc.nextDouble();

                    if(withdraw > 0 && withdraw <= ba)
                    {
                        ba = ba - withdraw;
                        System.out.println("Withdraw Successful");
                        System.out.println("Available Balance: " + ba);
                    }
                    else
                    {
                        System.out.println("Insufficient Balance or Invalid Amount");
                    }
                    break;

                case 4:
                    System.out.println("Enter Old PIN");
                    int oldPin = sc.nextInt();

                    if(oldPin == pin)
                    {
                        System.out.println("Enter New PIN");
                        int newPin = sc.nextInt();

                        if(newPin >= 1000 && newPin <= 9999 && newPin != pin)
                        {
                            pin = newPin;
                            System.out.println("PIN Changed Successfully");
                        }
                        else
                        {
                            System.out.println("Enter a different 4-digit PIN");
                        }
                    }
                    else
                    {
                        System.out.println("Incorrect Old PIN");
                    }
                    break;

                case 5:
                    System.out.println("Thank You for Using ATM");
                    break;

                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
        else
        {
            System.out.println("Invalid PIN. Access Denied!");
        }

        sc.close();
    }
}
