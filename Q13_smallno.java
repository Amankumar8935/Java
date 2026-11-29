import java.util.Scanner;
public class Q13_smallno {
     public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Enter first number: ");
      int var2 = var1.nextInt();
      System.out.print("Enter second number: ");
      int var3 = var1.nextInt();
      if (var2 < var3) {
         System.out.println("The Smallest number is: " + var2);
      } else {
         System.out.println("The Smallest number is: " + var3);
      }
}
}