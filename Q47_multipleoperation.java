/*Calculator banao jisme user multiple operations select kar sake aur Exit option bhi ho.*/
import java.util.*;

class Q47_multipleoperation
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        double result = sc.nextDouble();

        System.out.println("\n1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit");

        System.out.print("Enter Choice: ");
        int a = sc.nextInt();

        if(a == 5)
        {
            System.out.println("Final Result = " + result);
        }
        else
        {
            System.out.print("Enter Next Number: ");
            double num = sc.nextDouble();

            switch(a)
            {
                case 1: result += num; break;
                case 2: result -= num; break;
                case 3: result *= num; break;
                case 4:
                    if(num != 0)
                        result /= num;
                    else
                        System.out.println("Cannot divide by zero!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

            System.out.println("Current Result = " + result);

            System.out.print("Select Next Operation (1-5): ");
            int b = sc.nextInt();

            if(b == 5)
            {
                System.out.println("Final Result = " + result);
            }
            else
            {
                System.out.print("Enter Next Number: ");
                num = sc.nextDouble();

                switch(b)
                {
                    case 1: result += num; break;
                    case 2: result -= num; break;
                    case 3: result *= num; break;
                    case 4:
                        if(num != 0)
                            result /= num;
                        else
                            System.out.println("Cannot divide by zero!");
                        break;
                    default:
                        System.out.println("Invalid Choice!");
                }

                System.out.println("Current Result = " + result);

                System.out.print("Select Next Operation (1-5): ");
                int c = sc.nextInt();

                if(c == 5)
                {
                    System.out.println("Final Result = " + result);
                }
                else
                {
                    System.out.print("Enter Next Number: ");
                    num = sc.nextDouble();

                    switch(c)
                    {
                        case 1: result += num; break;
                        case 2: result -= num; break;
                        case 3: result *= num; break;
                        case 4:
                            if(num != 0)
                                result /= num;
                            else
                                System.out.println("Cannot divide by zero!");
                            break;
                        default:
                            System.out.println("Invalid Choice!");
                    }

                    System.out.println("Final Result = " + result);
                }
            }
        }

        sc.close();
    }
}
