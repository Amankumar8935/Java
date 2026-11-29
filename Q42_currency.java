/*User se currency code (INR, USD, EUR) input lo aur currency ka full name print karo.*/

import java.util.*;

class Q42_currency
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your Currency Code: ");
        String code = sc.nextLine().toUpperCase();

        switch(code)
        {
            case "INR":
                System.out.println("Indian Rupee");
                break;

            case "USD":
                System.out.println("United States Dollar");
                break;

            case "EUR":
                System.out.println("Euro");
                break;

            case "JPY":
                System.out.println("Japanese Yen");
                break;

            case "PKR":
                System.out.println("Pakistani Rupee");
                break;

            case "NPR":
                System.out.println("Nepalese Rupee");
                break;

            case "BTN":
                System.out.println("Bhutanese Ngultrum");
                break;

            default:
                System.out.println("Enter valid currency code");
                break;
        }
    }
}
