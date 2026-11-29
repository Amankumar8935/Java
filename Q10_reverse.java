import java.util.*;

public class Q10_reverse {
    public static void main(String args[])
{
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter 2 digit number");
      int a = sc.nextInt();
      int s= a%10;
      int c=a/10;
      int rev = s*10+c;
      System.out.println("Your reverse of two digit no is :- " + rev);
}
}
