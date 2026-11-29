/*
 User se 1–7 ke beech number input lo aur day name print karo.
*/
import java.util.*;
public class Q35_days
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number  1-7 to print Days :- ");
		int day= sc.nextInt();
		switch(day)
		{
			case 1: 
			System.out.println("Sunday");
			break;
			case 2: 
			System.out.println("Monday");
			break;
			case 3:
			System.out.println("Tuesday");
			break;
			case 4:
			System.out.println("Wednesday");
			break;
			case 5:
			System.out.println("Thursday");
			break;
			case 6:
			System.out.println("Friday");
			break;
			case 7:
			System.out.println("Saturday");
			break;
			default: 
			  System.out.println("Enter Valid number");
		}
	}
}