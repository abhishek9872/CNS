import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.security.MessageDigest;
import javax.swing.*;

public class LoginPage extends JFrame implements ActionListener {
    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginButton;

    LoginPage() {
        setTitle("Simple SHA-1 Login");
        setSize(300, 180);
        setLayout(new GridLayout(3, 2, 10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("Username:"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        add(new JLabel());
        loginButton = new JButton("Login");
        add(loginButton);

        loginButton.addActionListener(this);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String user = usernameField.getText();
        String pass = new String(passwordField.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter username and password!");
            return;
        }

        try {
            // Hash password using SHA-1
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] hash = md.digest(pass.getBytes());

            // Convert to hexadecimal string
            StringBuilder sb = new StringBuilder();
            for (byte b : hash)
                sb.append(String.format("%02x", b));

            // Save to file
            FileWriter fw = new FileWriter("password.txt", true);
            fw.write("Username: " + user + ", Hashed Password: " + sb.toString().toUpperCase() + "\n");
            fw.close();

            JOptionPane.showMessageDialog(this, "Password hashed & saved successfully!");
            usernameField.setText("");
            passwordField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}
