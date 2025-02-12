import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeGUI1 extends JFrame implements ActionListener {

    private JButton[][] buttons = new JButton[3][3];
    private JLabel playersLabel, winsLabel;
    private int player = 1;
    private int[][] board = new int[3][3];
    private int[] wins = new int[2];
    private int[] draws = new int[1];
    public TicTacToeGUI1() {
        setTitle("Tic Tac Toe");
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
        playersLabel.setFont(new Font("Verdana", Font.BOLD, 24));
        playersLabel.setForeground(Color.darkGray);
        playersLabel.setBackground(Color.RED);
        add(playersLabel, BorderLayout.NORTH);
        winsLabel = new JLabel("Player 1 wins: " + wins[0] + " Player 2 wins: " + wins[1] + " Draw: " + draws[0]);
        winsLabel.setFont(new Font("Verdana",Font.BOLD,24));
        winsLabel.setForeground(Color.DARK_GRAY);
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
            button.setText(player == 1 ? "X" : "O");

            if (checkWin(player)) {
                JOptionPane.showMessageDialog(this, "Player " + player + " wins!");
                wins[player - 1]++;
                resetBoard();
            } else if (checkDraw()) {
                JOptionPane.showMessageDialog(this, "It's a draw!");
                draws[0]++;
                resetBoard();
            } else {
                player = player == 1 ? 2 : 1;
                playersLabel.setText("Player " + player + "'s turn");
            }
        }
        winsLabel.setText("Player 1 wins: " + wins[0] + " Player 2 wins: " + wins[1] + " Draw: " + draws[0]);
    }

    private boolean checkWin(int player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                return true;
            }
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }
        return false;
    }

    private boolean checkDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    private void resetBoard() {
        player = 1;
        board = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
            }
        }
    }

    public static void main(String[] args) {
        new TicTacToeGUI1();
    }
}