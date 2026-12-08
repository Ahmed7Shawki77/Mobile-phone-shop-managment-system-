package gui;

import java.awt.Component;
import javax.swing.JOptionPane;

public class UIHelper {
    public static void showMessage(Component parent, String message) {
        JOptionPane.showMessageDialog(
                parent, message, "Information",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showError(Component parent, String message) {
        JOptionPane.showMessageDialog(
                parent, message, "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}
