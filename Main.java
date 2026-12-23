// File: Main.java
public class Main {
    public static void main(String[] args) {
        // Check if arguments are provided
        if (args.length > 0) {
            System.out.println("Application started with arguments:");
            for (String arg : args) {
                System.out.println(" - " + arg);
            }
        } else {
            System.out.println("Application started with no arguments.");
        }

        // Example logic
        System.out.println("Hello from Java!");
    }
}
