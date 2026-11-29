import java.util.*;
public class Q9 {
     public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 3 digit number");
        int a = sc.nextInt();
        int s=a%10;
        int c=a/10;
        int d=c%10;
        c=c/10;
        int sum=s+c+d;
        System.out.println("Your Sum of two digit no is:- "+ sum);
    }
}
