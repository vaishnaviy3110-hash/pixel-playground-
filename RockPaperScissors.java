
import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int playerScore = 0;
        int computerScore = 0;
        int draws = 0;

        boolean playAgain = true;

        System.out.println("================================");
        System.out.println("       🎀 TINY BATTLE 🎀");
        System.out.println("     ROCK PAPER SCISSORS");
        System.out.println("================================");

        while (playAgain) {

            System.out.println("\n1. 🪨 Rock");
            System.out.println("2. 📄 Paper");
            System.out.println("3. ✂️ Scissors");

            System.out.print("\nEnter your choice (1-3): ");

            String input = sc.nextLine();
            int playerChoice;

            try {
                playerChoice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            if (playerChoice < 1 || playerChoice > 3) {
                System.out.println("Invalid choice! Try again.");
                continue;
            }

            int computerChoice = random.nextInt(3) + 1;

            System.out.println("\nYour choice: "
                    + getChoiceName(playerChoice));

            System.out.println("Computer's choice: "
                    + getChoiceName(computerChoice));

            if (playerChoice == computerChoice) {

                System.out.println("\nIt's a draw! 🤝");
                draws++;

            } else if (
                    (playerChoice == 1 && computerChoice == 3) ||
                    (playerChoice == 2 && computerChoice == 1) ||
                    (playerChoice == 3 && computerChoice == 2)
            ) {

                System.out.println("\nYou win! 🎉");
                playerScore++;

            } else {

                System.out.println("\nComputer wins! 🤖");
                computerScore++;
            }

            System.out.println("\n========== SCOREBOARD ==========");
            System.out.println("Player:   " + playerScore);
            System.out.println("Computer: " + computerScore);
            System.out.println("Draws:    " + draws);
            System.out.println("================================");

            System.out.print("\nPlay again? (y/n): ");

            String answer = sc.nextLine().trim();

            if (answer.equalsIgnoreCase("n")) {
                playAgain = false;
            } else if (!answer.equalsIgnoreCase("y")) {
                System.out.println("Invalid response. Ending game!");
                playAgain = false;
            }
        }

        System.out.println("\n========== FINAL RESULTS ==========");
        System.out.println("Player score:   " + playerScore);
        System.out.println("Computer score: " + computerScore);
        System.out.println("Draws:          " + draws);

        if (playerScore > computerScore) {
            System.out.println("\n🏆 You are the champion!");
        } else if (computerScore > playerScore) {
            System.out.println("\n🤖 Computer wins!");
        } else {
            System.out.println("\n🤝 Overall match is a tie!");
        }

        System.out.println("\nThanks for playing! 💗");

        sc.close();
    }

    static String getChoiceName(int choice) {

        switch (choice) {
            case 1:
                return "🪨 Rock";

            case 2:
                return "📄 Paper";

            case 3:
                return "✂️ Scissors";

            default:
                return "Unknown";
        }
    }
}
