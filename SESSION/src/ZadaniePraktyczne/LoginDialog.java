package ZadaniePraktyczne;

import javax.swing.*;
import java.awt.*;

public class LoginDialog extends JDialog {

    JTextField loginField;
    JPasswordField passwordField;
    JButton loginButton;

    public LoginDialog(JFrame parent) {

        super(parent, "Logowanie", true);

        setLayout(new GridLayout(3,2,10,10));

        add(new JLabel("Login:"));
        loginField = new JTextField();
        add(loginField);

        add(new JLabel("Hasło:"));
        passwordField = new JPasswordField();
        add(passwordField);

        loginButton = new JButton("Zaloguj");
        add(new JLabel());
        add(loginButton);

        loginButton.addActionListener(e -> login());

        pack();
        setLocationRelativeTo(parent);
    }

    private void login() {

        String login = loginField.getText();
        String pass = new String(passwordField.getPassword());

        if(login.equals("admin") && pass.equals("admin123")) {

            Session.login = login;
            Session.role = "ADMIN";
            dispose();

        } else if(login.equals("user") && pass.equals("user123")) {

            Session.login = login;
            Session.role = "USER";
            dispose();

        } else {

            JOptionPane.showMessageDialog(this,"Błędny login lub hasło");
        }
    }
}
