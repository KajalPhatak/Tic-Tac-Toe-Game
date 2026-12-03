
import java.util.Scanner;

public class ConsoleGame {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        GameLogic game = new GameLogic();

        System.out.println("================================");
        System.out.println("       TIC TAC TOE GAME");
        System.out.println("================================");

        boolean playAgain = true;

        while (playAgain) {

            boolean gameOver = false;

            while (!gameOver) {

                printBoard(game);

                char player = game.getCurrentPlayer();

                System.out.print("Player " + player +
                        ", choose a box (1-9): ");

                String input = scanner.nextLine();

                int position;

                try {
                    position = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println(
                        "Invalid input! Please enter a number."
                    );
                    continue;
                }

                if (position < 1 || position > 9) {
                    System.out.println(
                        "Invalid move! Choose between 1 and 9."
                    );
                    continue;
                }

                int row = (position - 1) / 3;
                int col = (position - 1) % 3;

                if (!game.makeMove(row, col)) {
                    System.out.println(
                        "Box already occupied! Try again."
                    );
                    continue;
                }

                if (game.checkWinner()) {

                    printBoard(game);

                    System.out.println(
                        "Congratulations! Player " +
                        player + " Wins!"
                    );

                    gameOver = true;

                } else if (game.isDraw()) {

                    printBoard(game);

                    System.out.println("It's a Draw!");

                    gameOver = true;

                } else {
                    game.switchPlayer();
                }
            }

            System.out.print(
                "Do you want to play again? (yes/no): "
            );

            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("yes") ||
                answer.equalsIgnoreCase("y")) {

                game.resetGame();

                System.out.println(
                    "\nStarting a new game...\n"
                );

            } else {

                playAgain = false;

                System.out.println(
                    "Thank you for playing Tic-Tac-Toe!"
                );
            }
        }

        scanner.close();
    }

    // Display the game board
    private static void printBoard(GameLogic game) {

        char[][] board = game.getBoard();

        System.out.println();

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                int position = row * 3 + col + 1;

                if (board[row][col] == ' ') {
                    System.out.print(" " + position + " ");
                } else {
                    System.out.print(" " + board[row][col] + " ");
                }

                if (col < 2) {
                    System.out.print("|");
                }
            }

            System.out.println();

            if (row < 2) {
                System.out.println("---+---+---");
            }
        }

        System.out.println();
    }
}
