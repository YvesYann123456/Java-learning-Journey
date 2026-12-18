import java.util.Scanner; // Import Scanner class for input

public class Circle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create Scanner to read standard input
        final double PI = 3.14; // Define PI constant

        // Read radius as double
        double r = scanner.nextDouble();

        // Check if radius is negative
        if (r < 0) {
            System.out.println("Invalid Input"); // Print invalid input
            scanner.close(); // Close scanner
            return; // Terminate program
        }

        // Calculate area and circumference
        double area = PI * r * r;
        double circumference = 2.0 * PI * r;

        // Print with two decimal places, separated by a space
        System.out.printf("%.2f %.2f%n", area, circumference);

        scanner.close(); // Close scanner
    }
}