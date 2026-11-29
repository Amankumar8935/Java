import java.util.*;
public class Q6_swap {
    public static void main(String  args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER FIRST NUMBER");
        int a =sc.nextInt();
        System.out.println("Enter second number");
        int b= sc.nextInt();
        System.out.println("Before Swaping");
        System.out.println("First number of a:- "+ a);
        System.out.println("Second number of b:- "+ b);
        System.out.println("After Swaping");
        int c=a;
        a=b;
        b=c;
        System.out.println("First number of a:- "+ a);
        System.out.println("Second number of b:- "+ b);

    }
}
