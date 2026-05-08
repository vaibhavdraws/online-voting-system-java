import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame {

    JTextField emailField;
    JPasswordField passField;

    public Login() {
        setTitle("Login - Voting System");
        setSize(300, 200);
        setLayout(null);

        JLabel l1 = new JLabel("Email:");
        l1.setBounds(30, 30, 100, 25);
        add(l1);

        emailField = new JTextField();
        emailField.setBounds(120, 30, 130, 25);
        add(emailField);

        JLabel l2 = new JLabel("Password:");
        l2.setBounds(30, 70, 100, 25);
        add(l2);

        passField = new JPasswordField();
        passField.setBounds(120, 70, 130, 25);
        add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(30, 110, 100, 30);
        add(loginBtn);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(150, 110, 100, 30);
        add(registerBtn);

        // LOGIN ACTION
        loginBtn.addActionListener(e -> loginUser());

        // REGISTER REDIRECT
        registerBtn.addActionListener(e -> {
            new Register();
            dispose();
        });

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    // ---------------- LOGIN LOGIC ----------------

    void loginUser() {
        String email = emailField.getText();
        String password = new String(passField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields");
            return;
        }

        try {
            Connection con = DBconnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT voter_id, has_voted FROM voters WHERE email=? AND password=?"
            );

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("voter_id");
                boolean hasVoted = rs.getBoolean("has_voted");

                JOptionPane.showMessageDialog(this, "Login Successful");

                if (hasVoted) {
                    new Result();   // already voted → show result
                } else {
                    new Vote(userId); // go vote
                }

                dispose();

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Email or Password");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- MAIN ----------------

    public static void main(String[] args) {
        new Login();
    }
}
