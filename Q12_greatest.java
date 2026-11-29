import java.util.*;
public class Q12_greatest {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
         System.out.print("Enter first number: ");
         int a = sc.nextInt();
         System.out.print("Enter second number: ");
         int b = sc.nextInt();
         if(a>b)
         {
            System.out.println("The gratest number is: " + a);
         }
         else 
         {
            System.out.println("The greatest number is: " + b);
         }
    }
}
