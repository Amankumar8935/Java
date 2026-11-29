/*College Management Menu
- Student Admission
- Fee Payment
- Check Result
- Attendance
- Exit.*/

import java.util.*;

class Q52_college
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        double fee = 0;
        String course = "";

        System.out.println("===== COLLEGE MANAGEMENT SYSTEM =====");
        System.out.println("1. Student Admission");
        System.out.println("2. Fee Payment");
        System.out.println("3. Check Result");
        System.out.println("4. Attendance");
        System.out.println("5. Exit");

        System.out.print("Enter Your Choice: ");
        int choice = sc.nextInt();

        switch(choice)
        {
            case 1:
                System.out.println("----- Student Admission -----");
                System.out.println("1. INTER - Rs.10000");
                System.out.println("2. UG - Rs.20000");
                System.out.println("3. PG - Rs.60000");

                System.out.print("Select Course: ");
                int cou = sc.nextInt();

                switch(cou)
                {
                    case 1:
                        course = "INTER";
                        fee = 10000;
                        break;

                    case 2:
                        course = "UG";
                        fee = 20000;
                        break;

                    case 3:
                        course = "PG";
                        fee = 60000;
                        break;

                    default:
                        System.out.println("Invalid Course!");
                }

                if(fee > 0)
                {
                    System.out.println("Course: " + course);
                    System.out.println("Total Fee: Rs." + fee);

                    System.out.print("Enter Fee Amount: ");
                    double paid = sc.nextDouble();

                    if(paid == fee)
                    {
                        System.out.println("Admission Successful!");
                    }
                    else if(paid > fee)
                    {
                        System.out.println("Extra Amount: Rs." + (paid-fee));
                        System.out.println("Admission Successful!");
                    }
                    else
                    {
                        System.out.println("Insufficient Fee!");
                    }
                }
                break;

            case 2:
                System.out.println("----- Fee Payment -----");
                System.out.print("Enter Total Fee: ");
                double totalFee = sc.nextDouble();

                System.out.print("Enter Paid Fee: ");
                double paidFee = sc.nextDouble();

                if(paidFee == totalFee)
                {
                    System.out.println("Fee Paid Successfully!");
                }
                else if(paidFee < totalFee && paidFee >= 0)
                {
                    System.out.println("Remaining Fee: Rs." + (totalFee-paidFee));
                }
                else
                {
                    System.out.println("Invalid Fee Amount!");
                }
                break;

            case 3:
                System.out.println("----- Check Result -----");

                System.out.print("Enter Marks: ");
                int marks = sc.nextInt();

                if(marks >= 0 && marks <= 100)
                {
                    if(marks >= 40)
                    {
                        System.out.println("Result: PASS");
                        if(marks >= 80)
                            System.out.println("Grade: A");
                        else if(marks >= 60)
                            System.out.println("Grade: B");
                        else
                            System.out.println("Grade: C");
                    }
                    else
                    {
                        System.out.println("Result: FAIL");
                    }
                }
                else
                {
                    System.out.println("Invalid Marks!");
                }
                break;

            case 4:
                System.out.println("----- Attendance -----");

                System.out.print("Enter Total Classes: ");
                int total = sc.nextInt();

                System.out.print("Enter Present Classes: ");
                int present = sc.nextInt();

                if(total > 0 && present >= 0 && present <= total)
                {
                    double attendance = (present * 100.0) / total;

                    System.out.println("Attendance: " + attendance + "%");

                    if(attendance >= 75)
                    {
                        System.out.println("Eligible for Examination");
                    }
                    else
                    {
                        System.out.println("Not Eligible for Examination");
                    }
                }
                else
                {
                    System.out.println("Invalid Attendance Details!");
                }
                break;

            case 5:
                System.out.println("Thank You for Visiting!");
                break;

            default:
                System.out.println("Invalid Menu Choice!");
        }

        sc.close();
    }
}
