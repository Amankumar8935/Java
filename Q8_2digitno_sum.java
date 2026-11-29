import java.util.*;
public class Q8_2digitno_sum {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 digit number");
        int a = sc.nextInt();
        int s=a%10;
        int c=a/10;
        int sum=s+c;
        System.out.println("Your Sum of two digit no is:- "+ sum);
    }
}
