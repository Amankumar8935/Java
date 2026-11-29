/* User se character input lo aur vowel ya consonant identify karo.*/
import java.util.*;
public class Q36_vowel
{
 public static void main(String[] args)
 {
   	 Scanner sc = new Scanner(System.in);
	 System.out.println("Enter any Character: ");
	 char ch= sc.next().charAt(0);
	 switch(ch)
	 {
		case 'a':
		case 'e':
		case 'i':
		  case 'o':
		  case 'u':
		  System.out.println("This is Vowel " + ch);
		  default:
		  System.out.println("This is Consonent " + ch);
	  }
   }
}
