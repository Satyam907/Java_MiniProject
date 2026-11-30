import gui.MainFrame;

import javax.swing.*;

/**
 * Main – application entry point.
 * Sets the look-and-feel to the system default and launches the GUI
 * on the Event Dispatch Thread (EDT).
 */
public class Main {

    public static void main(String[] args) {
        // Apply system look and feel for native fonts / scrollbars
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());

            // ── Global UI tweaks ─────────────────────────────
            UIManager.put("OptionPane.background",        new java.awt.Color(22, 28, 48));
            UIManager.put("Panel.background",             new java.awt.Color(22, 28, 48));
            UIManager.put("OptionPane.messageForeground", new java.awt.Color(240, 242, 255));
            UIManager.put("Button.background",            new java.awt.Color(99, 102, 241));
            UIManager.put("Button.foreground",            java.awt.Color.WHITE);
            UIManager.put("ScrollBar.thumb",              new java.awt.Color(60, 70, 110));
            UIManager.put("ScrollBar.track",              new java.awt.Color(22, 28, 48));
        } catch (Exception ignored) {
            // Fall back to default L&F silently
        }

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
