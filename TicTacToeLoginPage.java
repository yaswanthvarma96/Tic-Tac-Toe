import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class TicTacToeLoginPage {
    private JFrame frame;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public TicTacToeLoginPage() {
        frame = new JFrame("Tic Tac Toe Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(new FlowLayout());

        JLabel usernameLabel = new JLabel("Username:");
        usernameField = new JTextField(10);

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField(10);

        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                try {
                    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/tictactoe", "root", "password");
                    Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT * FROM users WHERE username='" + username + "' AND password='" + password + "'");

                    if (rs.next()) {
                        frame.dispose();
                        new TicTacToeHomePage();
                    } else {
                        JOptionPane.showMessageDialog(frame, "Invalid username or password");
                    }

                    conn.close();
                } catch (SQLException ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
            }
        });

        frame.add(usernameLabel);
        frame.add(usernameField);
        frame.add(passwordLabel);
        frame.add(passwordField);
        frame.add(loginButton);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new TicTacToeLoginPage();
    }
}