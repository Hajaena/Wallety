package com.wallet.ui;

import com.wallet.application.WalletClient;
import com.wallet.infrastructure.MockWalletClient;
import com.wallet.shared.Result;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Arrays;

public class LoginPanel extends JPanel {
    public interface Listener {
        void onLoggedIn();
    }

    private final WalletClient client;
    private final Listener listener;
    private JComboBox<String> cmbUsers;
    private JPasswordField txtPin;
    private JButton btnLogin;

    public LoginPanel(WalletClient client, Listener listener) {
        this.client = client;
        this.listener = listener;
        init();
    }

    private void init() {
        setLayout(new BorderLayout());
        setBackground(AppTheme.BACKGROUND);

        // Header simple
        JPanel header = new JPanel();
        header.setBackground(AppTheme.PRIMARY);
        header.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel title = new JLabel("Porte-monnaie Électronique");
        title.setIcon(IconFactory.createCardIcon(28, Color.WHITE));
        title.setFont(AppTheme.FONT_TITLE);
        title.setForeground(Color.WHITE);
        header.add(title);
        
        add(header, BorderLayout.NORTH);

        // Formulaire centré avec GridBagLayout pour un meilleur contrôle
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(AppTheme.BORDER, 1),
            new EmptyBorder(40, 50, 40, 50)
        ));
        
        // Titre du formulaire
        JLabel formTitle = new JLabel("Connexion");
        formTitle.setFont(AppTheme.FONT_HEADING);
        formTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(formTitle);
        
        formPanel.add(Box.createVerticalStrut(30));
        
        // Utilisateur
        JLabel lblUser = new JLabel("Utilisateur");
        lblUser.setFont(AppTheme.FONT_BODY_BOLD);
        lblUser.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(lblUser);
        
        formPanel.add(Box.createVerticalStrut(8));
        
        cmbUsers = new JComboBox<>();
        AppTheme.styleComboBox(cmbUsers);
        cmbUsers.setMaximumSize(new Dimension(320, 40));
        cmbUsers.setPreferredSize(new Dimension(320, 40));
        cmbUsers.setAlignmentX(Component.CENTER_ALIGNMENT);
        populateUsers();
        formPanel.add(cmbUsers);
        
        formPanel.add(Box.createVerticalStrut(20));
        
        // PIN
        JLabel lblPin = new JLabel("Code PIN");
        lblPin.setFont(AppTheme.FONT_BODY_BOLD);
        lblPin.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(lblPin);
        
        formPanel.add(Box.createVerticalStrut(8));
        
        txtPin = new JPasswordField();
        AppTheme.styleTextField(txtPin);
        txtPin.setMaximumSize(new Dimension(320, 40));
        txtPin.setPreferredSize(new Dimension(320, 40));
        txtPin.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtPin.addActionListener(e -> performLogin());
        formPanel.add(txtPin);
        
        formPanel.add(Box.createVerticalStrut(30));
        
        // Bouton de connexion - utilise la méthode helper du thème
        btnLogin = AppTheme.createButton("Se connecter", AppTheme.PRIMARY, AppTheme.PRIMARY_HOVER);
        btnLogin.setPreferredSize(new Dimension(320, 45));
        btnLogin.setMaximumSize(new Dimension(320, 45));
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.addActionListener(e -> performLogin());
        formPanel.add(btnLogin);
        
        formPanel.add(Box.createVerticalStrut(15));
        
        // Astuce
        JLabel hint = new JLabel(getHintText());
        hint.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        hint.setForeground(AppTheme.TEXT_SECONDARY);
        hint.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(hint);
        
        centerWrapper.add(formPanel);
        add(centerWrapper, BorderLayout.CENTER);
    }

    private void populateUsers() {
        if (client instanceof MockWalletClient) {
            String[] names = ((MockWalletClient) client).usernames();
            Arrays.sort(names);
            for (String n : names) {
                cmbUsers.addItem(n);
            }
        } else {
            cmbUsers.addItem("Carte à puce");
        }
    }

    private String getHintText() {
    if (client instanceof MockWalletClient) {
        return "→ Votre porte-monnaie électronique";
    }
    return "• Insérez votre carte et entrez votre PIN";
}

    private void performLogin() {
        String u = (String) cmbUsers.getSelectedItem();
        String p = new String(txtPin.getPassword());
        
        Result<Void> r = client.login(u, p);
        
        if (r.isOk()) {
            txtPin.setText("");
            listener.onLoggedIn();
        } else {
            JOptionPane.showMessageDialog(
                this,
                r.error(),
                "Erreur de connexion",
                JOptionPane.ERROR_MESSAGE
            );
            txtPin.setText("");
            txtPin.requestFocus();
        }
    }

    public void resetForm() {
        txtPin.setText("");
        if (cmbUsers.getItemCount() > 0) {
            cmbUsers.setSelectedIndex(0);
        }
    }
}