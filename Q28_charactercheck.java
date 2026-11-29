import java.util.*;
public class Q28_charactercheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character: ");
        char ch = sc.next().charAt(0);
         if(ch>='A' && ch<='Z')
         {
            System.out.println("The character is an uppercase letter:- "+ch);
         }
         else if(ch>='a' && ch<='z')
         {
            System.out.println("The character is a lowercase letter:- " +ch);
         }
         else if(ch>='0' && ch<='9')
         {
            System.out.println("The character is a digit:- " +ch);
         }
         else
         {
            System.out.println("The character is a special character:- " +ch);
         }
    }
}
