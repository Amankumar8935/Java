/* Restaurant Billing System
- Food menu selection
- Quantity input
- Total bill calculation
- Discount calculation
- GST calculation
- Final bill generation.*/
import java.util.*;

class Q50_restaurant
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        double total = 0, discount, gst, finalBill;
        int quantity, price = 0;

        System.out.println("===== FOOD MENU =====");
        System.out.println("Press 1 for Veg Thali - Rs.160");
        System.out.println("Press 2 for Fast Food - Rs.100");
        System.out.println("Press 3 for Sweet - Rs.50");
        System.out.println("Press 4 for Chaat - Rs.40");

        System.out.print("Select Food Item: ");
        int choice = sc.nextInt();

        switch(choice)
        {
            case 1:
                price = 160;
                System.out.println("You selected Veg Thali");
                break;

            case 2:
                price = 100;
                System.out.println("You selected Fast Food");
                break;

            case 3:
                price = 50;
                System.out.println("You selected Sweet");
                break;

            case 4:
                price = 40;
                System.out.println("You selected Chaat");
                break;

            default:
                System.out.println("Invalid Food Selection");
                return;
        }

        System.out.print("Enter Quantity: ");
        quantity = sc.nextInt();

        total = price * quantity;

        discount = total * 3 / 100;
        double amount = total - discount;

        gst = amount * 5 / 100;

        finalBill = amount + gst;

        System.out.println("\n===== FINAL RESTAURANT BILL =====");
        System.out.println("Food Price      : Rs." + price);
        System.out.println("Quantity        : " + quantity);
        System.out.println("Total Bill      : Rs." + total);
        System.out.println("Discount (3%)   : Rs." + discount);
        System.out.println("After Discount  : Rs." + amount);
        System.out.println("GST (5%)        : Rs." + gst);
        System.out.println("--------------------------------");
        System.out.println("Final Bill      : Rs." + finalBill);
        System.out.println("================================");

        sc.close();
    }
}
