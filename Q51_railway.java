/* Railway Reservation System
- Train selection
- Ticket category
- Passenger details
- Seat availability
- Fare calculation
- Booking confirmation.*/
import java.util.*;

class Q51_railway
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int fare = 0, seats = 100;
        String train = "", category = "";

        System.out.println("===== SELECT TRAIN =====");
        System.out.println("1. Rajdhani Express");
        System.out.println("2. Shatabdi Express");
        System.out.println("3. Vande Bharat Express");

        int a = sc.nextInt();

        switch(a)
        {
            case 1:
                train = "Rajdhani Express";
                System.out.println("1. 1st AC - Rs.600");
                System.out.println("2. 2nd AC - Rs.400");
                System.out.println("3. 3rd AC - Rs.200");
                System.out.println("4. Sleeper - Rs.100");
                System.out.println("5. General - Rs.50");

                int as = sc.nextInt();

                switch(as)
                {
                    case 1: fare = 600; category = "1st AC"; break;
                    case 2: fare = 400; category = "2nd AC"; break;
                    case 3: fare = 200; category = "3rd AC"; break;
                    case 4: fare = 100; category = "Sleeper"; break;
                    case 5: fare = 50; category = "General"; break;
                    default: System.out.println("Invalid category"); return;
                }
                break;

            case 2:
                train = "Shatabdi Express";
                System.out.println("1. 1st AC - Rs.1000");
                System.out.println("2. 2nd AC - Rs.800");
                System.out.println("3. 3rd AC - Rs.700");
                System.out.println("4. Sleeper - Rs.300");
                System.out.println("5. General - Rs.100");

                int as1 = sc.nextInt();

                switch(as1)
                {
                    case 1: fare = 1000; category = "1st AC"; break;
                    case 2: fare = 800; category = "2nd AC"; break;
                    case 3: fare = 700; category = "3rd AC"; break;
                    case 4: fare = 300; category = "Sleeper"; break;
                    case 5: fare = 100; category = "General"; break;
                    default: System.out.println("Invalid category"); return;
                }
                break;

            case 3:
                train = "Vande Bharat Express";
                System.out.println("1. Executive Class - Rs.2000");
                System.out.println("2. Chair Car - Rs.1500");

                int as2 = sc.nextInt();

                switch(as2)
                {
                    case 1: fare = 2000; category = "Executive Class"; break;
                    case 2: fare = 1500; category = "Chair Car"; break;
                    default: System.out.println("Invalid category"); return;
                }
                break;

            default:
                System.out.println("Invalid Train Selection");
                return;
        }

        sc.nextLine();

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("How many tickets do you want: ");
        int ticket = sc.nextInt();

        if(ticket > 0 && ticket <= seats)
        {
            int total = fare * ticket;

            System.out.println("\n===== BOOKING CONFIRMATION =====");
            System.out.println("Passenger Name : " + name);
            System.out.println("Age            : " + age);
            System.out.println("Address        : " + address);
            System.out.println("Train          : " + train);
            System.out.println("Ticket Type    : " + category);
            System.out.println("Ticket Price   : Rs." + fare);
            System.out.println("Total Tickets  : " + ticket);
            System.out.println("Total Fare     : Rs." + total);
            System.out.println("Booking Status : Confirmed");
        }
        else
        {
            System.out.println("Seats Not Available");
        }

        sc.close();
    }
}
