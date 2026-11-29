import java.util.*;
public class Q21_gmarks {
    public static void main(String[] args)
    {
     Scanner sc = new Scanner(System.in);
    System.out.println("Enter Your Marks");
    int marks = sc.nextInt();

    if(marks>=90)
    {
        System.out.println("Your Grade:- A+");
    }
      else if (marks >= 60 && marks <= 89) {
            System.out.println("Your Grade: B");
        }
        else if(marks >40 && marks <=59)
        {
            System.out.println("Your Grade:- C");
        }
        else if(marks<=40)
    { 
        System.out.println("Your  Fail");
    }
    else 
    {
        System.out.println("Invalid Marks");
    }
    }
}
