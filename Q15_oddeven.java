import java.util.*;

public class Q15_oddeven {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any Number :- ");
        int a =sc.nextInt();
        if(a%2==0)
        {
            System.out.println("This is Even number:- " + a);
        }
        else 
        {
            System.out.println("This is Odd number:- " + a);
        }
    }
}
