import java.util.Scanner;

public class CustomCountdownTimer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Custom Countdown Timer ---");

        System.out.print("Enter the starting number for the countdown: ");
        int startNumber = scanner.nextInt();
        if (startNumber <= 0) {
            System.out.println("Invalid input. Please enter a positive number to start the countdown.");
        } else {
            System.out.println("\nStarting countdown from " + startNumber + "...");
            for (int i = startNumber; i >= 1; i--) {
                System.out.println(i);
            }
            System.out.println("Blast Off!");
        }

        // Close the scanner
        scanner.close();
    }
}