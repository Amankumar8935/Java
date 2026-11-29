import java.util.*;
public class Q5_circle {
    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        double pi=3.14;
        double l;
        System.out.print("Enter Radius of circle:-  ");
        l=sc.nextDouble();
        Double area =pi*l*l;
        System.out.print("Area of circle is:- " + area);
        
    }
}
