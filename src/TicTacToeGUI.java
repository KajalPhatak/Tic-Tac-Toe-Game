
import javax.swing.*;
import java.awt.*;

public class TicTacToeGUI extends JFrame {

    private GameLogic game;
    private JButton[][] buttons;
    private JLabel statusLabel;
    private JButton resetButton;

    public TicTacToeGUI() {

        game = new GameLogic();

        setTitle("Tic Tac Toe Game");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Title
        JLabel titleLabel = new JLabel(
            "TIC TAC TOE",
            SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.BLUE);

        add(titleLabel, BorderLayout.NORTH);

        // Game board
        JPanel boardPanel = new JPanel(
            new GridLayout(3, 3, 5, 5)
        );

        boardPanel.setBackground(Color.DARK_GRAY);

        buttons = new JButton[3][3];

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                JButton button = new JButton("");

                button.setFont(
                    new Font("Arial", Font.BOLD, 50)
                );

                button.setBackground(Color.WHITE);
                button.setFocusPainted(false);

                final int r = row;
                final int c = col;

                button.addActionListener(e -> makeMove(r, c));

                buttons[row][col] = button;
                boardPanel.add(button);
            }
        }

        add(boardPanel, BorderLayout.CENTER);

        // Status label
        statusLabel = new JLabel(
            "Player X's Turn",
            SwingConstants.CENTER
        );

        statusLabel.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        add(statusLabel, BorderLayout.SOUTH);

        // Reset button
        resetButton = new JButton("Play Again");

        resetButton.setFont(
            new Font("Arial", Font.BOLD, 18)
        );

        resetButton.addActionListener(e -> resetGame());

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1));
        bottomPanel.add(statusLabel);
        bottomPanel.add(resetButton);

        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // Handle mouse click
    private void makeMove(int row, int col) {

        char player = game.getCurrentPlayer();

        if (!game.makeMove(row, col)) {
            return;
        }

        buttons[row][col].setText(
            String.valueOf(player)
        );

        buttons[row][col].setEnabled(false);

        if (player == 'X') {
            buttons[row][col].setForeground(Color.BLUE);
        } else {
            buttons[row][col].setForeground(Color.RED);
        }

        if (game.checkWinner()) {

            statusLabel.setText(
                "Player " + player + " Wins!"
            );

            highlightWinner();
            disableAllButtons();

        } else if (game.isDraw()) {

            statusLabel.setText("It's a Draw!");

            disableAllButtons();

        } else {

            game.switchPlayer();

            statusLabel.setText(
                "Player " + game.getCurrentPlayer() + "'s Turn"
            );
        }
    }

    // Highlight winning boxes
    private void highlightWinner() {

        char[][] board = game.getBoard();
        char winner = game.getCurrentPlayer();

        for (int i = 0; i < 3; i++) {

            if (board[i][0] == winner &&
                board[i][1] == winner &&
                board[i][2] == winner) {

                for (int j = 0; j < 3; j++) {
                    buttons[i][j].setBackground(Color.GREEN);
                }
                return;
            }

            if (board[0][i] == winner &&
                board[1][i] == winner &&
                board[2][i] == winner) {

                for (int j = 0; j < 3; j++) {
                    buttons[j][i].setBackground(Color.GREEN);
                }
                return;
            }
        }

        if (board[0][0] == winner &&
            board[1][1] == winner &&
            board[2][2] == winner) {

            for (int i = 0; i < 3; i++) {
                buttons[i][i].setBackground(Color.GREEN);
            }
            return;
        }

        if (board[0][2] == winner &&
            board[1][1] == winner &&
            board[2][0] == winner) {

            for (int i = 0; i < 3; i++) {
                buttons[i][2 - i].setBackground(Color.GREEN);
            }
        }
    }

    // Disable all buttons
    private void disableAllButtons() {

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setEnabled(false);
            }
        }
    }

    // Reset game
    private void resetGame() {

        game.resetGame();

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {

                buttons[row][col].setText("");
                buttons[row][col].setEnabled(true);
                buttons[row][col].setBackground(Color.WHITE);
            }
        }

        statusLabel.setText("Player X's Turn");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
            () -> new TicTacToeGUI()
        );
    }
}
