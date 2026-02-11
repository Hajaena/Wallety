package com.wallet.ui;

import javax.swing.*;
import java.awt.*;

public final class AppTheme {
    private AppTheme() {}
    public static final Color PRIMARY = new Color(30, 41, 59);
    public static final Color ACCENT = new Color(13, 148, 136);
    public static final Color MUTED = new Color(100, 116, 139);
    public static void apply() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        Font base = new Font("Segoe UI", Font.PLAIN, 18);
        UIManager.put("Button.font", base);
        UIManager.put("Label.font", base);
        UIManager.put("TextField.font", base);
        UIManager.put("PasswordField.font", base);
        UIManager.put("ComboBox.font", base);
        UIManager.put("Panel.background", new Color(248, 250, 252));
    }
}
