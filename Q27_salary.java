import java.util.*;

public class Q27_salary {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the basic salary: ");
            double basicSalary = sc.nextDouble();
            if(basicSalary<=15000)
            {
                Double bouns=basicSalary*0.20;
                System.out.println("The total salary is: $" + (basicSalary+bouns));
            }
            else if(basicSalary>15000 && basicSalary<30000)
            {
                Double bouns=basicSalary*0.15;
                System.out.println("The total salary is: $" + (basicSalary+bouns));
            }
            else if(basicSalary>=30000)
            {
                Double bouns=basicSalary*0.10;
                System.out.println("The total salary is: $" + (basicSalary+bouns));
            }
            else
            {
                System.out.println("Invalid input");
            }
        }
}
