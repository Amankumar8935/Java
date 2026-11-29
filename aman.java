import java.util.Scanner; // Import Scanner class
 class aman {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create Scanner object

        System.out.print("Enter your name: ");
        String name = scanner.nextLine(); // Read a string input

        System.out.print("Enter your age: ");
        int age = scanner.nextInt(); // Read an integer input

        System.out.print("Enter your salary: ");
        double salary = scanner.nextDouble(); // Read a double input

        System.out.println("Hello, " + name + "! You are " + age + " years old and earn " + salary);

        scanner.close(); // Close the scanner
    }
}
