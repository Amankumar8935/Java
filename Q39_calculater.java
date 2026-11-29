/*Simple calculator banao using +, -, *, /, %. */
import java.util.*;
public class Q39_calculater
{
    public static void main(String[] args)
	{
	   Scanner sc = new Scanner(System.in);
	   System.out.println("Calculater");
	   System.out.print("Enter any 2 no :- ");
	   int a = sc.nextInt();
	   int b= sc.nextInt();
	   System.out.println("Press 1 for Addition +");
	   System.out.println("Press 2 for Subtraction - ");
	   System.out.println("Press 3 for Multiplication *");
	   System.out.println("Press 4 for Division /");
	   System.out.println("Press 5 for Modulas % ");
	   int ch=sc.nextInt();
	   
	   switch(ch)
	   {
		    case 1:
			int sum=a+b;
			System.out.println("Your output: " + sum);
			break;
			case 2:
			int sub=a-b;
			System.out.println("Your output: " + sub);
			break;
			case 3:
			int mult=a*b;
			System.out.println("Your output: " + mult);
			break;
			case 4:
			int div=a/b;
			System.out.println("Your output: " + div);
			break;
			case 5:
			int moud=a%b;
			System.out.println("Your output: " + moud);
			break;
			default:
			System.out.println("Please enter the valid choose");
	   }
	}
}