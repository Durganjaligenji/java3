import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    static int bestScore = Integer.MAX_VALUE; 

    public static void main(String[] args) {
        System.out.println("🎮 Welcome to the Number Guessing Game!");
        boolean playAgain;

        do {
            playGame();
            playAgain = restartPrompt();
        } while (playAgain);

        System.out.println("Thanks for playing! Goodbye 👋");
    }

   
    public static void playGame() {
        int range = selectDifficulty();
        int numberToGuess = random.nextInt(range) + 1;

        int attempts = 0;
        int maxAttempts = 5; 
        boolean guessedCorrectly = false;

        System.out.println("\nI’ve picked a number between 1 and " + range + ". Can you guess it?");

        while (attempts < maxAttempts) {
            System.out.print("Enter your guess: ");
            int guess;

            if (!scanner.hasNextInt()) {
                System.out.println("❌ Please enter a valid number!");
                scanner.next();
                continue;
            }

            guess = scanner.nextInt();
            attempts++;

            if (guess == numberToGuess) {
                System.out.println("✅ Correct! You guessed the number in " + attempts + " attempts.");
                guessedCorrectly = true;
                break;
            } else if (guess > numberToGuess) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("Too low! Try again.");
            }
        }

        if (!guessedCorrectly) {
            System.out.println("❌ Out of attempts! The correct number was " + numberToGuess + ".");
        } else {
            updateBestScore(attempts);
        }
    }

    
    public static int selectDifficulty() {
        System.out.println("\nSelect Difficulty Level:");
        System.out.println("1. Easy (1-50)");
        System.out.println("2. Medium (1-100)");
        System.out.println("3. Hard (1-200)");
        System.out.print("Enter your choice (1/2/3): ");

        int choice;
        while (true) {
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                switch (choice) {
                    case 1: return 50;
                    case 2: return 100;
                    case 3: return 200;
                    default:
                        System.out.print("❌ Invalid choice. Please enter 1, 2, or 3: ");
                }
            } else {
                System.out.print("❌ Invalid input. Enter 1, 2, or 3: ");
                scanner.next(); // clear invalid input
            }
        }
    }

    public static boolean restartPrompt() {
        System.out.print("\nDo you want to play again? (yes/no): ");
        String response = scanner.next().toLowerCase();
        return response.startsWith("y");
    }

    
    public static void updateBestScore(int attempts) {
        if (attempts < bestScore) {
            bestScore = attempts;
            System.out.println("🎉 New High Score! Best attempt: " + bestScore + " guesses.");
        } else {
            System.out.println("⭐ Your best attempt so far: " + bestScore + " guesses.");
        }
    }
}
