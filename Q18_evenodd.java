import java.util.*;

public class Q18_evenodd {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Three number");
        int a = sc.nextInt();
        int b=a%10;
         a=a/10;
        int d=a%10;
        int e=a/10;
        int sum=b+d+e;
        System.out.println("Your Sum:-  " + sum);
        if(sum%2==0)
        {
            System.out.println("This is even number:- " + sum);
        }
        else 
        {
            System.out.print("This is odd number:-  " + sum);
        }
    }
}
