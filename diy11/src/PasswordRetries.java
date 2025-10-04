import java.util.Scanner;

public class PasswordRetries {
    public static void main(String[] args) {
        // geanrate a password scret
        final String CORRECT_PASSWORD = "secret123";
        final int MAX_ATTEMPTS = 3;

        Scanner scanner = new Scanner(System.in);
        int attempts = 0;
        boolean loggedIn = false;

        System.out.println("--- System Login ---");

        // The while loop continues as long as the user hasn't logged in AND
        // the number of attempts is less than the maximum.
        while (attempts < MAX_ATTEMPTS && !loggedIn) {

            // Increment the attempt counter at the start of the loop
            attempts++;

            System.out.print("Attempt " + attempts + ": Enter password: ");
            String inputPassword = scanner.nextLine();

            // Check if the entered password matches the correct one
            if (inputPassword.equals(CORRECT_PASSWORD)) {
                System.out.println("Login Successful!");
                loggedIn = true; // Set flag to exit the loop
            } else {
                // If incorrect, check if the user has attempts left
                int attemptsLeft = MAX_ATTEMPTS - attempts;

                if (attemptsLeft > 0) {
                    System.out.println("Incorrect password. You have " + attemptsLeft + " attempts left.");
                }
            }
        }

        // After the loop finishes, check if the user was NOT logged in
        if (!loggedIn) {
            System.out.println("Account Crashed due to too much login. Please contact support.");
        }

        // Close the scanner
        scanner.close();
    }
}