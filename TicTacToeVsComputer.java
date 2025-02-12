import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeVsComputer extends JFrame implements ActionListener {
    private JButton[][] buttons = new JButton[3][3];
    private JLabel playersLabel, winsLabel;
    private int player = 1;
    private int[][] board = new int[3][3];
    private int[] wins = new int[2];

    public TicTacToeVsComputer() {
        setTitle("Tic Tac Toe - vs Computer");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col] = new JButton("");
                buttons[row][col].setFont(new Font("Arial", Font.PLAIN, 50));
                buttons[row][col].setBackground(Color.PINK);
                buttons[row][col].addActionListener(this);
                boardPanel.add(buttons[row][col]);
            }
        }

        add(boardPanel, BorderLayout.CENTER);

        playersLabel = new JLabel("Player 1's turn");
        playersLabel.setFont(new Font("Arial", Font.BOLD, 24));
        playersLabel.setBackground(Color.RED);
        add(playersLabel, BorderLayout.NORTH);

        winsLabel = new JLabel("Player 1 wins: " + wins[0] + " Player 2 wins: " + wins[1]);
        add(winsLabel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();
        int row = 0, col = 0;
        boolean found = false;

        for (int i = 0; i < 3 && !found; i++) {
            for (int j = 0; j < 3 && !found; j++) {
                if (buttons[i][j] == button) {
                    row = i;
                    col = j;
                    found = true;
                }
            }
        }

        if (board[row][col] == 0) {
            board[row][col] = player;
            button.setText("X"); // Player always uses "X"
            System.out.println("Player " + player + "'s move made at row " + row + ", col " + col); // Debug output

            if (checkWin(player)) {
                if (player == 1) {
                    JOptionPane.showMessageDialog(this, "Player 1 wins!");
                    wins[0]++;
                } else {
                    JOptionPane.showMessageDialog(this, "Computer wins!");
                    wins[1]++;
                }
                resetBoard();
            } else if (checkDraw()) {
                JOptionPane.showMessageDialog(this, "It's a draw!");
                resetBoard();
            } else {
                player = player == 1 ? 2 : 1; // Update player
                playersLabel.setText(player == 1 ? "Player 1's turn" : "Computer's turn");
                if (player == 2) { // Computer's move
                    System.out.println("Computer's move being made..."); // Debug output
                    computerMove();
                }
            }
        }

        winsLabel.setText("Player 1 wins: " + wins[0] + " Player 2 wins: " + wins[1]);
    }

    private void computerMove() {
        // Simplicity: Randomly select an empty cell for the computer's move
        int row, col;
        do {
            row = (int) (Math.random() * 3);
            col = (int) (Math.random() * 3);
        } while (board[row][col] != 0);

        board[row][col] = 2; // Computer's move
        buttons[row][col].setText("O"); // Set button text to "O"

        if (checkWin(2)) {
            JOptionPane.showMessageDialog(this, "Computer wins!");
            wins[1]++;
            resetBoard();
        } else if (checkDraw()) {
            JOptionPane.showMessageDialog(this, "It's a draw!");
            resetBoard();
        } else {
            player = 1; // Update player
            playersLabel.setText("Player 1's turn");
        }
    }

    private boolean checkWin(int player) {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true; // Row win
            }
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                return true; // Column win
            }
        }
        // Check diagonals
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true; // Diagonal win (top-left to bottom-right)
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true; // Diagonal win (top-right to bottom-left)
        }
        return false; // No win
    }

    private boolean checkDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == 0) {
                    return false; // Empty cell found, not a draw
                }
            }
        }
        return true; // All cells filled, it's a draw
    }

    private void resetBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = 0;
                buttons[i][j].setText("");
            }
        }
        player = 1;
        playersLabel.setText("Player 1's turn");
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new TicTacToeVsComputer();
            }
        });
    }
}