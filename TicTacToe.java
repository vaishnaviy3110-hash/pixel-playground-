
import java.util.Scanner;

public class TicTacToe {

    // Game board
    static String[][] board = new String[3][3];

    // Scanner for user input
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Fill the board with empty positions
        initializeBoard();

        System.out.println("================================");
        System.out.println("       PIXEL TIC-TAC-TOE");
        System.out.println("================================");

        System.out.println("Player 1: 🐱 Kitty");
        System.out.println("Player 2: 🐻 Bear");

        boolean gameOver = false;
        int currentPlayer = 1;

        // Display the initial board
        displayBoard();

        // Main game loop
        while (!gameOver) {

            String symbol;

            if (currentPlayer == 1) {
                symbol = "🐱";
                System.out.println("\nPlayer 1 (Kitty) turn!");
            } else {
                symbol = "🐻";
                System.out.println("\nPlayer 2 (Bear) turn!");
            }

            // Ask player for position
            System.out.print("Enter row (1-3): ");
            int row = sc.nextInt();

            System.out.print("Enter column (1-3): ");
            int col = sc.nextInt();

            // Convert position to array index
            row--;
            col--;

            // Validate the position
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid position! Try again.");
                continue;
            }

            // Check whether position is already occupied
            if (!board[row][col].equals(" ")) {
                System.out.println("Oops! This position is occupied.");
                System.out.println("Choose another position.");
                continue;
            }

            // Place player's character
            board[row][col] = symbol;

            // Immediately display updated board
            displayBoard();

            // Check winner
            if (checkWinner(symbol)) {

                if (currentPlayer == 1) {
                    System.out.println("\n🎉 Kitty wins! 🐱");
                } else {
                    System.out.println("\n🎉 Bear wins! 🐻");
                }

                gameOver = true;
            }

            // Check for draw
            else if (isBoardFull()) {
                System.out.println("\nIt's a draw! 🤝");
                gameOver = true;
            }

            // Switch player
            else {
                currentPlayer = (currentPlayer == 1) ? 2 : 1;
            }
        }

        System.out.println("\nThanks for playing Pixel Tic-Tac-Toe!");
        sc.close();
    }

    // Initialize empty board
    static void initializeBoard() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = " ";
            }
        }
    }

    // Display game board
    static void displayBoard() {

        System.out.println("\n       GAME BOARD");

        for (int i = 0; i < 3; i++) {

            System.out.print("   ");

            for (int j = 0; j < 3; j++) {

                String cell = board[i][j];

                if (cell.equals(" ")) {
                    cell = String.valueOf(i * 3 + j + 1);
                }

                System.out.print(" " + cell + " ");

                if (j < 2) {
                    System.out.print("|");
                }
            }

            System.out.println();

            if (i < 2) {
                System.out.println("  -----------------");
            }
        }
    }

    // Check winning combinations
    static boolean checkWinner(String symbol) {

        // Check rows
        for (int i = 0; i < 3; i++) {

            if (board[i][0].equals(symbol) &&
                board[i][1].equals(symbol) &&
                board[i][2].equals(symbol)) {

                return true;
            }
        }

        // Check columns
        for (int j = 0; j < 3; j++) {

            if (board[0][j].equals(symbol) &&
                board[1][j].equals(symbol) &&
                board[2][j].equals(symbol)) {

                return true;
            }
        }

        // Check first diagonal
        if (board[0][0].equals(symbol) &&
            board[1][1].equals(symbol) &&
            board[2][2].equals(symbol)) {

            return true;
        }

        // Check second diagonal
        if (board[0][2].equals(symbol) &&
            board[1][1].equals(symbol) &&
            board[2][0].equals(symbol)) {

            return true;
        }

        return false;
    }

    // Check whether board is full
    static boolean isBoardFull() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (board[i][j].equals(" ")) {
                    return false;
                }
            }
        }

        return true;
    }
}
