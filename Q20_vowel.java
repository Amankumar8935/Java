
import java.util.*;
public class Q20_vowel {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any character");
        char ch =sc.next().charAt(0);
        if(ch=='a'|| ch=='e'|| ch=='i'|| ch=='o' || ch=='u'||ch=='A'|| ch=='E'|| ch=='I'|| ch=='O' || ch=='U')
        {
            System.out.println("This is Vowel");
        }
        else
        {
            System.out.println("This is Consonent");
        }

    }
}
