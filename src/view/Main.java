
package view;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MenuUtama menu = new MenuUtama();
            menu.setLocationRelativeTo(null);
            menu.setVisible(true);
        });
    }
}
