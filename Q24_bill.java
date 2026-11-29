import java.util.*;

public class Q24_bill {
    public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);  
           System.out.println("Enter the amount of bill: ");
           double billunit = sc.nextDouble();
           if(billunit<=100 && billunit>=0)
           {
            double amount = billunit*2;
            System.out.println("The total amount is: $" + amount);

           }
           else if(billunit>100 && billunit<=200)
           {
            double amount = billunit*3;
            System.out.println("The total amount is: $" + amount);
           }
           else if(billunit>200)
           {
            double amount = billunit*5;
            System.out.println("The total amount is: $" + amount);
           }
           else 
           {
            System.out.println("Invalid input");
           }
        }
}
