import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        final int LOWER = 1;
        final int UPPER = 100;
        final int MAX_ATTEMPTS = 7;

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        int roundNumber = 1;

        System.out.println("🎮 Welcome to the Number Guessing Game!");
        System.out.println("Guess the number between " + LOWER + " and " + UPPER + ".");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts each round.\n");

        while (true) {
            int secretNumber = random.nextInt(UPPER - LOWER + 1) + LOWER;
            int attemptsLeft = MAX_ATTEMPTS;

            System.out.println("🔥 --- Round " + roundNumber + " ---");

            boolean won = false;

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess (" + attemptsLeft + " attempts left): ");

                if (scanner.hasNextInt()) {
                    int guess = scanner.nextInt();

                    if (guess == secretNumber) {
                        System.out.println("✅ Correct! You guessed it!");
                        score++;
                        won = true;
                        break;
                    } else if (guess < secretNumber) {
                        System.out.println("📈 Too low!");
                    } else {
                        System.out.println("📉 Too high!");
                    }
                } else {
                    System.out.println("❌ Enter a valid number!");
                    scanner.next(); // clear invalid input
                }

                attemptsLeft--;
            }

            if (!won) {
                System.out.println("💥 Game Over! Number was: " + secretNumber);
            }

            System.out.println("🏆 Score: " + score + "/" + roundNumber + " rounds won\n");

            System.out.print("Play again? (y/n): ");
            String choice = scanner.next().trim().toLowerCase();

            if (!choice.equals("y")) {
                System.out.println("\n🎉 Thanks for playing!");
                System.out.println("Final Score: " + score + " wins!");
                break;
            }

            roundNumber++;
        }

        scanner.close();
    }
}
