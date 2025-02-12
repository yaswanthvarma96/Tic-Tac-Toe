import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class TicTacToeHomePage {

    private JFrame frame;
    private JButton startButton;
    private JButton vsComputerButton;

    public TicTacToeHomePage() {
        frame = new JFrame("Tic Tac Toe");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 300);
        frame.setLayout(new FlowLayout());

        startButton = new JButton("Start Game");
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new TicTacToeGUI1();
            }
        });

        vsComputerButton = new JButton("Vs Computer");
        vsComputerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new TicTacToeVsComputer(); // Start vs Computer game
            }
        });

        Dimension buttonSize = new Dimension(150, 50);
        startButton.setPreferredSize(buttonSize);
        vsComputerButton.setPreferredSize(buttonSize);

        // Change background color of buttons
        startButton.setBackground(Color.BLUE);
        startButton.setForeground(Color.WHITE);
        vsComputerButton.setBackground(Color.GREEN);
        vsComputerButton.setForeground(Color.WHITE);

        // Change background color of frame
        frame.getContentPane().setBackground(Color.LIGHT_GRAY);

        frame.add(startButton);
        frame.add(vsComputerButton);

        frame.add(Box.createVerticalStrut(130));

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new TicTacToeHomePage();
    }
}
