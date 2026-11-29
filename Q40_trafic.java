/*User se traffic signal color input lo: Red, Yellow, Green. Corresponding action print karo.*/
import java.util.*;

class Q40_trafic
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Trafic colour");
		String  s =sc.nextLine();
		switch(s)
		{
			case "Red":
			System.out.println("Stop");
			break;
			case "Yellow":
			System.out.println("Wait");
			break;
			case "Green":
			System.out.println("Go Go");
			break;
			default:
			System.out.print("Enter the valid colour name");
			break;
		}
	}
}