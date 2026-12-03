
public class GameLogic {

    private char[][] board;
    private char currentPlayer;

    // Constructor
    public GameLogic() {
        board = new char[3][3];
        currentPlayer = 'X';
        initializeBoard();
    }

    // Initialize empty board
    private void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = ' ';
            }
        }
    }

    // Get current player
    public char getCurrentPlayer() {
        return currentPlayer;
    }

    // Get board
    public char[][] getBoard() {
        return board;
    }

    // Make a move
    public boolean makeMove(int row, int col) {

        if (row < 0 || row >= 3 ||
            col < 0 || col >= 3) {
            return false;
        }

        if (board[row][col] != ' ') {
            return false;
        }

        board[row][col] = currentPlayer;
        return true;
    }

    // Switch player
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    // Check winner
    public boolean checkWinner() {

        for (int i = 0; i < 3; i++) {

            // Check rows
            if (board[i][0] == currentPlayer &&
                board[i][1] == currentPlayer &&
                board[i][2] == currentPlayer) {
                return true;
            }

            // Check columns
            if (board[0][i] == currentPlayer &&
                board[1][i] == currentPlayer &&
                board[2][i] == currentPlayer) {
                return true;
            }
        }

        // Check diagonal
        if (board[0][0] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][2] == currentPlayer) {
            return true;
        }

        if (board[0][2] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][0] == currentPlayer) {
            return true;
        }

        return false;
    }

    // Check draw
    public boolean isDraw() {

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {

                if (board[row][col] == ' ') {
                    return false;
                }
            }
        }

        return !checkWinner();
    }

    // Reset game
    public void resetGame() {
        initializeBoard();
        currentPlayer = 'X';
    }
}
