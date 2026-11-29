import java.util.*;
public class Q23_groces {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
       System.out.println("Enter Your Salary");
       Double ta;
       Double da;
       Double hra;
       int salary = sc.nextInt();
            if(salary>=100000)
            {
             ta=salary*0.2;
              da=salary*0.1;
             hra=salary*0.3;
              Double gross_salary=salary+ta+da+hra;
            System.out.println("Gross Salary: " + gross_salary);
            }
            else if(salary>=50000 &&salary<100000)
            {
                 ta=salary*0.15;
                 da= salary*0.08;
                 hra=salary*0.25;
                  Double gross_salary=salary+ta+da+hra;
            System.out.println("Gross Salary: " + gross_salary);
            }
            else if(salary>=30000 && salary<50000)
            {
                 ta =salary*0.1;
             da=salary*0.1;
                 hra=salary*0.1;
                  Double gross_salary=salary+ta+da+hra;
            System.out.println("Gross Salary: " + gross_salary);
            }
            else 
            {
                System.out.println("Your salary is less than 30000");
            }
            
    }

}
