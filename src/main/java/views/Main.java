package views;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Pastikan UI berjalan di EDT agar thread-safe
        SwingUtilities.invokeLater(() -> {
            try {
                // Gunakan tampilan sistem operasi agar lebih native
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Fallback ke default Swing L&F
            }
            new LoginFrame().setVisible(true);
        });
    }
}
