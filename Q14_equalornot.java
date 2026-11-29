import java.util.Scanner;

public class Q14_equalornot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int a =sc.nextInt();
        System.out.println("Enter second number");
        int b= sc.nextInt();
         if(a==b)
         {
            System.out.println("Both are equal");
         }
         else 
         {
            System.out.println("Not Equal");
         }
    }
}
