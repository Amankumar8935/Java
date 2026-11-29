import java.util.*;
public class Q27_shopping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the total shopping amount: ");
        double shoppingAmount = sc.nextDouble();
        if(shoppingAmount<=1000)
        {
            
            System.out.println("No discount applicable. The total amount is: $" + shoppingAmount);
        }
        else if(shoppingAmount>1000 && shoppingAmount<=5000)
        {
            Double discount=shoppingAmount*0.5;
            System.out.println("The total amount after discount is: $" + (shoppingAmount-discount));
        }
        else if(shoppingAmount>5000 && shoppingAmount<=10000)
        {
            Double discount=shoppingAmount*0.10;
            System.out.println("The total amount after discount is: $" + (shoppingAmount-discount));
        }
        else if(shoppingAmount>10000)
        {
         
            Double discount=shoppingAmount*0.20;
            System.out.println("The total amount after discount is: $" + (shoppingAmount-discount));
        }
        else
        {
            System.out.println("Invalid input");
        }
    }
}
