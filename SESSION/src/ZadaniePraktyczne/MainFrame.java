package ZadaniePraktyczne;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    JMenu sprzedazMenu;
    JMenu raportyMenu;
    JMenu usersMenu;

    JLabel statusBar;

    public MainFrame() {

        setTitle("System Obsługi Sklepu");
        setSize(600,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createMenu();
        createStatusBar();
    }

    private void createMenu() {

        JMenuBar bar = new JMenuBar();

        sprzedazMenu = new JMenu("Sprzedaż");
        raportyMenu = new JMenu("Raporty");
        usersMenu = new JMenu("Zarządzanie użytkownikami");

        bar.add(sprzedazMenu);
        bar.add(raportyMenu);

        if(Session.role.equals("ADMIN")) {
            bar.add(usersMenu);
        }

        if(Session.role.equals("USER")) {
            raportyMenu.setEnabled(false);
        }

        setJMenuBar(bar);
    }

    private void createStatusBar() {

        statusBar = new JLabel(
                "Zalogowano jako: "
                        + Session.login
                        + " | Rola: "
                        + Session.role
        );

        statusBar.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));

        add(statusBar, BorderLayout.SOUTH);
    }
}
