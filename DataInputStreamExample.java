import java.io.DataInputStream;
import java.io.IOException;

public class DataInputStreamExample {
    public static void main(String[] args) {
        DataInputStream dis = new DataInputStream(System.in);

        try {
            System.out.print("Enter your name: ");
            String name = dis.readLine(); // Read a string input

            System.out.print("Enter your age: ");
            int age = Integer.parseInt(dis.readLine()); // Read an integer input

            System.out.println("Hello, " + name + "! You are " + age + " years old.");
        } catch (IOException e) {
            System.out.println("Error reading input: " + e.getMessage());
        }
    }
}
