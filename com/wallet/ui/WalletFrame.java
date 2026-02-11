package com.wallet.ui;

import com.wallet.application.WalletClient;

import javax.swing.*;
import java.awt.*;

public class WalletFrame extends JFrame implements LoginPanel.Listener, WalletPanel.Listener {
    private final WalletClient client; private final CardLayout layout = new CardLayout(); private final JPanel root = new JPanel(layout);
    private LoginPanel loginPanel; private WalletPanel walletPanel;
    public WalletFrame(WalletClient client) { this.client = client; AppTheme.apply(); init(); }
    private void init() {
        setTitle("Porte-monnaie"); setSize(960, 640); setDefaultCloseOperation(EXIT_ON_CLOSE);
        loginPanel = new LoginPanel(client, this); walletPanel = new WalletPanel(client, this);
        root.add(loginPanel, "login"); root.add(walletPanel, "wallet"); setContentPane(root); layout.show(root, "login"); setLocationRelativeTo(null);
    }
    public void onLoggedIn() { layout.show(root, "wallet"); walletPanel.refreshBalance(); }
    public void onLogout() { layout.show(root, "login"); }
}
