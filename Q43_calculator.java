/*Menu-driven calculator banao:
- 1. Addition
- 2. Subtraction
- 3. Multiplication
- 4. Division */
import java.util.*;

class Q43_calculator
{
    public static void main(String args[])
	{
	 Scanner sc = new Scanner(System.in);
	 System.out.println("Press 1 to 4");
	 System.out.println("Press 1 for Addition");
	 System.out.println("Press 2  for Subtraction ");
	 System.out.println("Press 3  for Multiplication");
	 System.out.println("Press 4  for Division ");
	 int a =sc.nextInt();
	 System.out.println("Enter any two number");
	 Double f1=sc.nextDouble();
	 Double f2=sc.nextDouble();
	 switch(a)
	 {
		 case 1:
		 System.out.println("You press 1 for Addition ");
		 Double sum=f1+f2;
		 System.out.println("Your result is : " + sum );
		 break;
		 case 2:
		 System.out.println("You press 2 for Subtraction  ");
		 Double sub=f1-f2;
		 System.out.println("Your result is : " + sub );
		 break;
		 case 3:
		 System.out.println("You press 3 for Multipilcation ");
		 Double mult=f1*f2;
		 System.out.println("Your result is : " + mult );
		 break;
		 case 4:
		 System.out.println("You press 4 for Division ");
		Double div=f1/f2;
		 System.out.println("Your result is : " + div );
		 break;
		 default:
		 System.out.println("press only 1 to 4 ");
	 }
	}
}