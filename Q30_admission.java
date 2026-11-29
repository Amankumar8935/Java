import java.util.Scanner;

public class Q30_admission {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your 12th Marks:");
        int a = sc.nextInt();

        if(a >= 0 && a <= 100) {

            if(a >= 60) {
                System.out.println("Eligible for Entrance");

                System.out.println("Enter Entrance Marks:");
                int b = sc.nextInt();

                if(b >= 0 && b <= 100) {
                    if(b >= 50) {
                        System.out.println("Admission Confirmed");
                    }
                    else {
                        System.out.println("Not Eligible for Admission");
                    }
                }
                else {
                    System.out.println("Invalid Entrance Marks");
                }
            }
            else {
                System.out.println("Not Eligible for Admission");
            }
        }
        else {
            System.out.println("Invalid 12th Marks");
        }

        sc.close();
    }
}
