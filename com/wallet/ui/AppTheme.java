package com.wallet.ui;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public final class AppTheme {
    private AppTheme() {}
    
    // Couleurs principales - plus contrastées
    public static final Color PRIMARY = new Color(37, 99, 235);      
    public static final Color PRIMARY_DARK = new Color(29, 78, 216);
    public static final Color PRIMARY_HOVER = new Color(59, 130, 246); 
    
    public static final Color SUCCESS = new Color(22, 163, 74);        
    public static final Color SUCCESS_HOVER = new Color(34, 197, 94);
    public static final Color DANGER = new Color(220, 38, 38);         
    public static final Color DANGER_HOVER = new Color(239, 68, 68);
    
    public static final Color BACKGROUND = new Color(243, 244, 246);   
    public static final Color SURFACE = Color.WHITE;
    
    public static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    public static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    public static final Color BORDER = new Color(209, 213, 219);
    
    // Polices
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BODY_BOLD = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_LARGE = new Font("Segoe UI", Font.BOLD, 48);
    
    public static void apply() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        
        UIManager.put("Button.font", FONT_BODY);
        UIManager.put("Label.font", FONT_BODY);
        UIManager.put("TextField.font", FONT_BODY);
        UIManager.put("PasswordField.font", FONT_BODY);
        UIManager.put("ComboBox.font", FONT_BODY);
        UIManager.put("Panel.background", BACKGROUND);
    }
    
    public static JButton createButton(String text, Color bgColor, Color hoverColor) {
        JButton button = new JButton(text);
        button.setFont(FONT_BODY_BOLD);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.setMargin(new Insets(10, 20, 10, 20));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(hoverColor);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    public static void styleTextField(JTextField field) {
        field.setFont(FONT_BODY);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
    }
    
    public static void styleComboBox(JComboBox<?> combo) {
        combo.setFont(FONT_BODY);
        combo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
    }
}