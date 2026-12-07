
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("==================================");
        System.out.println("       🔮 MYSTERY NUMBER 🔮");
        System.out.println("==================================");
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("Can you guess what it is?");
        System.out.println("----------------------------------");

        while (guess != secretNumber) {

            System.out.print("Enter your guess (1-100): ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid whole number!");
                sc.next();
                continue;
            }

            guess = sc.nextInt();

            if (guess < 1 || guess > 100) {
                System.out.println("Oops! Choose a number between 1 and 100.");
                continue;
            }

            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too low! Try a higher number. ⬆️");
            } 
            else if (guess > secretNumber) {
                System.out.println("Too high! Try a lower number. ⬇️");
            } 
            else {
                System.out.println("----------------------------------");
                System.out.println("🎉 YAY! You guessed it correctly!");
                System.out.println("The mystery number was: " + secretNumber);
                System.out.println("Total attempts: " + attempts);
                System.out.println("----------------------------------");
                System.out.println("Thanks for playing! 💜");
            }
        }

        sc.close();
    }
}
