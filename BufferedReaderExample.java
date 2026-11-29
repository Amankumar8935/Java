import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderExample {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter your name: ");
        String name = reader.readLine(); // Reads a string

        System.out.print("Enter your age: ");
        int age = Integer.parseInt(reader.readLine()); // Reads an integer

        System.out.println("Hello, " + name + "! You are " + age + " years old.");
    }
}
