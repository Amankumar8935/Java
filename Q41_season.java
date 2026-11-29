/*User se season name(month name) input lo aur season name print karo.*/
import java.util.*;

class Q41_season
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Month Name:");
        String month = sc.nextLine().toLowerCase();

        switch(month)
        {
            case "january":
            case "february":
            case "march":
            case "april":
                System.out.println("Spring Season");
                break;

            case "may":
            case "june":
                System.out.println("Summer Season");
                break;

            case "july":
            case "august":
            case "september":
                System.out.println("Rainy Season");
                break;

            case "october":
            case "november":
            case "december":
                System.out.println("Winter Season");
                break;

            default:
                System.out.println("Invalid Month");
        }
    }
}
