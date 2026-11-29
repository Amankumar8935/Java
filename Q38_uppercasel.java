/*User se alphabet input lo aur check karo ki woh uppercase hai ya lowercase.
*/
import java.util.*;

public class Q38_uppercasel {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any Character: ");
        char ch = sc.next().charAt(0);

        switch (Character.isUpperCase(ch) ? 1 :
                Character.isLowerCase(ch) ? 2 : 3) {

            case 1:
                System.out.println("Uppercase Alphabet");
                break;

            case 2:
                System.out.println("Lowercase Alphabet");
                break;

            case 3:
                System.out.println("Not an Alphabet");
                break;
        }

        sc.close();
    }
}
