
import java.util.Scanner;

public class Q17_eachdigitequal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 Digit number");
        int a = sc.nextInt();
        int b =a%10;
        int c=a/10;
        if(b==c)
        {
            System.out.println("Each digit are equal");
        }
        else 
        {
            System.out.println("Each digit are not equal");
        }
    }
}
