
import java.util.Scanner;

public class Q16_4div {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number:-  ");
        int  a= sc.nextInt();
        if(a%4==0)
        {
            System.out.println(" Yes Divisible By 4");
        }
        else 
        {
            System.out.println(" No Divisible By 4");
        }
    }
}
