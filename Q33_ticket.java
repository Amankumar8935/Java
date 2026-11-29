
import java.util.*;

public class Q33_ticket {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your Age: ");
        int age = sc.nextInt();

        int seats = 100;

        if(age >= 18 && age <= 120) {

            System.out.println("You are eligible for Booking.");

            System.out.print("How many seats do you want? ");
            int seat = sc.nextInt();

            if(seat > 0 && seat <= seats) {

                System.out.println("Press 1 for General");
                System.out.println("Press 2 for Sleeper");
                System.out.println("Press 3 for AC");

                System.out.print("Enter Your Choice: ");
                int choose = sc.nextInt();

                if(choose == 1) {
                    System.out.println("Ticket Category: General");
                }
                else if(choose == 2) {
                    System.out.println("Ticket Category: Sleeper");
                }
                else if(choose == 3) {
                    System.out.println("Ticket Category: AC");
                }
                else {
                    System.out.println("Invalid Category!");
                    sc.close();
                    return;
                }

                System.out.println("Congratulations! Ticket Booked.");
                System.out.println("Booked Seats: " + seat);
                System.out.println("Available Seats: " + (seats - seat));

            }
            else {
                System.out.println("Invalid Seat Quantity!");
            }

        }
        else {
            System.out.println("You are not eligible for Booking.");
        }

        sc.close();
    }
}
