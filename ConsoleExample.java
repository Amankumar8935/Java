import java.io.*;

public class ConsoleExample {
    public static void main(String[] args) {
        java.io.Console console = System.console();

        if (console != null) {
            String name = console.readLine("Enter your name: ");
            int age = Integer.parseInt(console.readLine("Enter your age: "));

            System.out.println("Hello, " + name + "! You are " + age + " years old.");
        } else {
            System.out.println("Console not available");
        }
    }
}
