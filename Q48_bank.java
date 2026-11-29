/*Bank account type selection banao: Savings, Current, Salary Account. Account type ke basis par features print karo.*/

import java.util.*;

class Q48_bank
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Account Type ");
		System.out.println("Press 1 for Saving Account");
		System.out.println("Press 2 for Current Account");
		System.out.println("Press 3 for Salary Account");
		int a = sc.nextInt();
		switch(a) 
		{
			case 1:
			System.out.println("Your Account Type is Saving Account ");
			System.out.println("Fetures :");
			System.out.println("2% Interest on your Availabal amount");
			System.out.println("Minimum Balance is 1000");
			System.out.println("Limited Transaction as par bank rule");
			break;
			case 2:
		    System.out.println("Your Account Type is Current Account ");
			System.out.println("Fetures :");
			System.out.print("NO Interest on your Availabal amount");
			System.out.println("Suitable for business owner");
			System.out.println("High  Transaction rule as par bank rule");
			break;	
			case 3:
			System.out.println("Your Account Type is Salary Account ");
			System.out.println("Fetures :");
			System.out.print("Monthly Salary Credited");
			System.out.println("Minimum Balance is 0");
			System.out.println("Available Credit card and Debit card");
			break;
			default:
            System.out.println("No bank Account ");
			break;
		}
	}
}