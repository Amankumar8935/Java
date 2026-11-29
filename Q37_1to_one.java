/*ser se number input lo (1–5) aur us number ko words mein print karo. Example: 1 → One.*/
import java.util.*;
public class Q37_1to_one
{
    public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number 1-5 : ");
		int a =sc.nextInt();
		
		switch(a)
		{    
		  
			case 1:
			System.out.print("ONE");
			break;
			case 2:
			System.out.print("TWO");
			break;
			case 3:
			System.out.print("THREE");
			break;
			case 4:
			System.out.print("FOUR");
			break;
			case 5:
			System.out.print("FIVE");
			break;
			default:
			System.out.print("Enter valid Rnage");
		}
	}
}