package com.wallet.ui;

import com.wallet.application.WalletClient;

import javax.swing.*;
import java.awt.*;

public class WalletFrame extends JFrame implements LoginPanel.Listener, WalletPanel.Listener {
    private final WalletClient client;
    private final CardLayout layout = new CardLayout();
    private final JPanel root = new JPanel(layout);
    private LoginPanel loginPanel;
    private WalletPanel walletPanel;

    public WalletFrame(WalletClient client) {
        this.client = client;
        AppTheme.apply();
        init();
    }

    private void init() {
        setTitle("Porte-monnaie Électronique");
        setSize(900, 700);
        setMinimumSize(new Dimension(800, 600));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        loginPanel = new LoginPanel(client, this);
        walletPanel = new WalletPanel(client, this);

        root.setBackground(AppTheme.BACKGROUND);
        root.add(loginPanel, "login");
        root.add(walletPanel, "wallet");

        setContentPane(root);
        layout.show(root, "login");

        setLocationRelativeTo(null);
    }

    @Override
    public void onLoggedIn() {
        layout.show(root, "wallet");
        walletPanel.refreshBalance();
    }

    @Override
    public void onLogout() {
        layout.show(root, "login");
        loginPanel.resetForm();
    }
}