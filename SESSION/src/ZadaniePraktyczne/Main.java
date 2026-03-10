package ZadaniePraktyczne;

import ZadaniePraktyczne.LoginDialog;
import ZadaniePraktyczne.MainFrame;
import ZadaniePraktyczne.Session;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame();

        LoginDialog login = new LoginDialog(frame);
        login.setVisible(true);

        if(Session.login != null) {

            MainFrame main = new MainFrame();
            main.setVisible(true);

        } else {
            System.exit(0);
        }
    }
}