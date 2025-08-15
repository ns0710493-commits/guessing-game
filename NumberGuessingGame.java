import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("=== Welcome to the Number Guessing Game! ===");

        boolean playAgain;
        do {
            int target = rand.nextInt(100) + 1;
            int maxAttempts = 7;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it!");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess (" + (attempts + 1) + "/" + maxAttempts + "): ");
                if (scanner.hasNextInt()) {
                    int guess = scanner.nextInt();
                    attempts++;

                    if (guess < 1 || guess > 100) {
                        System.out.println("Your guess must be between 1 and 100.");
                    } else if (guess < target) {
                        System.out.println("Too low.");
                    } else if (guess > target) {
                        System.out.println("Too high.");
                    } else {
                        System.out.println("
                         Correct! You guessed it in " + attempts + " attempts.");
                        guessedCorrectly = true;
                        break;
                    }
                } else {
                    System.out.println("Invalid input! Please enter a number.");
                    scanner.next(); 
                }
            }

            if (!guessedCorrectly) {
                System.out.println("You ran out of attempts! The correct number was: " + target);
            }

            scanner.nextLine(); 
            System.out.print("Would you like to play again? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            playAgain = response.equals("yes");

        } while (playAgain);

        System.out.println("Thanks for playing! Goodbye ");
        
    }
}