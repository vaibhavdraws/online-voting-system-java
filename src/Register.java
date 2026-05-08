import javax.swing.*;
import java.sql.*;

public class Register extends JFrame {

    JTextField nameField, emailField;
    JPasswordField passField;

    public Register() {
        setTitle("Register - Voting System");
        setSize(300, 250);
        setLayout(null);

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(30, 30, 100, 25);
        add(l1);

        nameField = new JTextField();
        nameField.setBounds(120, 30, 130, 25);
        add(nameField);

        JLabel l2 = new JLabel("Email:");
        l2.setBounds(30, 70, 100, 25);
        add(l2);

        emailField = new JTextField();
        emailField.setBounds(120, 70, 130, 25);
        add(emailField);

        JLabel l3 = new JLabel("Password:");
        l3.setBounds(30, 110, 100, 25);
        add(l3);

        passField = new JPasswordField();
        passField.setBounds(120, 110, 130, 25);
        add(passField);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(30, 160, 100, 30);
        add(registerBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(150, 160, 100, 30);
        add(backBtn);

        // REGISTER ACTION
        registerBtn.addActionListener(e -> registerUser());

        // BACK TO LOGIN
        backBtn.addActionListener(e -> {
            new Login();
            dispose();
        });

        setVisible(true);
    }

    // ---------------- REGISTER LOGIC ----------------

    void registerUser() {
        String name = nameField.getText();
        String email = emailField.getText();
        String password = new String(passField.getPassword());

        // validation
        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields required");
            return;
        }

        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this, "Invalid email");
            return;
        }

        try {
            Connection con = DBconnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO voters (name, email, password) VALUES (?, ?, ?)"
            );

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Registered Successfully");

            new Login();
            dispose();

        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "Email already exists");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}