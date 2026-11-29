/*Days in Month program banao. Month number input lo aur us month mein kitne days hain print karo. February ke liye leap year bhi consider karo.*/

import java.io.*;

class Q44_daymonth
{
    public static void main(String args[]) throws IOException
    {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        System.out.print("Enter month number (1-12): ");
        int a = Integer.parseInt(br.readLine());

        switch(a)
        {
            case 1:
                System.out.println("January - 31 Days");
                break;

            case 2:
                System.out.print("Enter the Year: ");
                int year = Integer.parseInt(br.readLine());

                if(year % 400 == 0 ||
                   (year % 4 == 0 && year % 100 != 0))
                {
                    System.out.println("February - 29 Days");
                }
                else
                {
                    System.out.println("February - 28 Days");
                }
                break;

            case 3:
                System.out.println("March - 31 Days");
                break;

            case 4:
                System.out.println("April - 30 Days");
                break;

            case 5:
                System.out.println("May - 31 Days");
                break;

            case 6:
                System.out.println("June - 30 Days");
                break;

            case 7:
                System.out.println("July - 31 Days");
                break;

            case 8:
                System.out.println("August - 31 Days");
                break;

            case 9:
                System.out.println("September - 30 Days");
                break;

            case 10:
                System.out.println("October - 31 Days");
                break;

            case 11:
                System.out.println("November - 30 Days");
                break;

            case 12:
                System.out.println("December - 31 Days");
                break;

            default:
                System.out.println("Invalid Month! Enter 1 to 12.");
                break;
        }

    }
}
