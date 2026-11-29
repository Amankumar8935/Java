import java.util.*;

public class Q19_negorpos {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number");
        byte a =sc.nextByte();
        System.out.println("Your number:-  " + a);
        if(a>0)
        {
            System.out.println("This is positive:-  "+ a);
        }
        else 
        {
            System.out.println("This is Nagative:- "+ a);
        }
    }
}
