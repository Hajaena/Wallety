package com.wallet.ui;

import com.wallet.application.WalletClient;
import com.wallet.shared.Result;
import com.wallet.infrastructure.MockWalletClient;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class LoginPanel extends JPanel {
    public interface Listener { void onLoggedIn(); }
    private final WalletClient client; private final Listener listener;
    private JComboBox<String> cmbUsers; private JPasswordField txtPin; private JButton btnLogin;

    public LoginPanel(WalletClient client, Listener listener) { this.client = client; this.listener = listener; init(); }
    private void init() {
        setLayout(new BorderLayout());
        JPanel header = new JPanel(); header.setBackground(AppTheme.PRIMARY); header.setBorder(BorderFactory.createEmptyBorder(8,16,8,16));
        JLabel title = new JLabel("Authentification"); title.setFont(new Font("Segoe UI", Font.BOLD, 24)); title.setForeground(Color.WHITE);
        header.add(title); add(header, BorderLayout.NORTH);

        JPanel wrapper = new JPanel(new GridBagLayout()); wrapper.setOpaque(false);
        GridBagConstraints wc = new GridBagConstraints(); wc.gridx = 0; wc.gridy = 0; wc.anchor = GridBagConstraints.CENTER; wc.insets = new Insets(32,0,32,0); wc.weightx = 1; wc.weighty = 1;

        JPanel card = new JPanel(new GridBagLayout()); card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(224, 224, 224)),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)));

        GridBagConstraints c = new GridBagConstraints(); c.insets = new Insets(6,6,6,6); c.anchor = GridBagConstraints.WEST; c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0; c.gridy = 0; card.add(new JLabel("Utilisateur"), c);
        c.gridx = 1; c.gridy = 0; cmbUsers = new JComboBox<>(); populateUsers(); cmbUsers.setPreferredSize(new Dimension(240, 32)); card.add(cmbUsers, c);

        c.gridx = 0; c.gridy = 1; card.add(new JLabel("PIN"), c);
        c.gridx = 1; c.gridy = 1; txtPin = new JPasswordField(); txtPin.setPreferredSize(new Dimension(240, 32)); card.add(txtPin, c);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0)); actions.setOpaque(false);
        btnLogin = new JButton("Se connecter"); btnLogin.setOpaque(true); btnLogin.setContentAreaFilled(true); btnLogin.setBorderPainted(false);
        btnLogin.setBackground(new Color(76,175,80)); btnLogin.setForeground(Color.WHITE);
        actions.add(btnLogin);

        c.gridx = 0; c.gridy = 2; c.gridwidth = 2; card.add(actions, c);

        wrapper.add(card, wc);
        add(wrapper, BorderLayout.CENTER);

        btnLogin.addActionListener(e -> performLogin());
        JRootPane rp = SwingUtilities.getRootPane(this); if (rp != null) rp.setDefaultButton(btnLogin);
    }
    private void populateUsers() { if (client instanceof MockWalletClient) { String[] names = ((MockWalletClient)client).usernames(); Arrays.sort(names); for (String n : names) cmbUsers.addItem(n);} else { cmbUsers.addItem("carte"); } }
    private void performLogin() { String u = (String)cmbUsers.getSelectedItem(); String p = new String(txtPin.getPassword()); Result<Void> r = client.login(u,p); if (r.isOk()) { listener.onLoggedIn(); } else { JOptionPane.showMessageDialog(this, r.error(), "Erreur", JOptionPane.ERROR_MESSAGE); } }
}
