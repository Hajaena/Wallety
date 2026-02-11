package com.wallet.ui;

import com.wallet.application.WalletClient;
import com.wallet.shared.Formatters;
import com.wallet.shared.Result;

import javax.swing.*;
import java.awt.*;

public class WalletPanel extends JPanel {
    public interface Listener { void onLogout(); }
    private final WalletClient client; private final Listener listener;
    private JLabel lblBalance; private JTextField txtAmount; private JButton btnCredit; private JButton btnDebit; private JButton btnRefresh; private JButton btnLogout;
    public WalletPanel(WalletClient client, Listener listener) { this.client = client; this.listener = listener; init(); }
    private void init() {
        setLayout(new BorderLayout());
        JPanel header = new JPanel(new BorderLayout()); header.setBackground(AppTheme.PRIMARY); header.setBorder(BorderFactory.createEmptyBorder(8,16,8,16));
        JLabel title = new JLabel("Porte-monnaie"); title.setFont(new Font("Segoe UI", Font.BOLD, 24)); title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);
        btnLogout = new JButton("Se d\u00E9connecter"); btnLogout.setOpaque(true); btnLogout.setContentAreaFilled(true); btnLogout.setBorderPainted(false);
        btnLogout.setBackground(AppTheme.MUTED); btnLogout.setForeground(Color.WHITE); header.add(btnLogout, BorderLayout.EAST); add(header, BorderLayout.NORTH);

        JPanel wrapper = new JPanel(new GridBagLayout()); wrapper.setOpaque(false);
        GridBagConstraints wc = new GridBagConstraints(); wc.gridx = 0; wc.gridy = 0; wc.anchor = GridBagConstraints.CENTER; wc.insets = new Insets(32,0,32,0); wc.weightx = 1; wc.weighty = 1;

        JPanel card = new JPanel(new GridBagLayout()); card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(224,224,224)),
                BorderFactory.createEmptyBorder(16,16,16,16)));

        GridBagConstraints c = new GridBagConstraints(); c.insets = new Insets(6,6,6,6); c.anchor = GridBagConstraints.WEST; c.fill = GridBagConstraints.HORIZONTAL;

        JPanel topLine = new JPanel(new BorderLayout()); topLine.setOpaque(false);
        JLabel balanceLabel = new JLabel("Solde");
        btnRefresh = new JButton("Actualiser"); btnRefresh.setOpaque(true); btnRefresh.setContentAreaFilled(true); btnRefresh.setBorderPainted(false);
        btnRefresh.setBackground(AppTheme.ACCENT); btnRefresh.setForeground(Color.WHITE);
        topLine.add(balanceLabel, BorderLayout.WEST); topLine.add(btnRefresh, BorderLayout.EAST);
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2; card.add(topLine, c);

        lblBalance = new JLabel("-"); lblBalance.setFont(new Font("Segoe UI", Font.BOLD, 44)); lblBalance.setForeground(new Color(33,33,33));
        c.gridx = 0; c.gridy = 1; c.gridwidth = 2; card.add(lblBalance, c);

        c.gridwidth = 1;
        c.gridx = 0; c.gridy = 2; card.add(new JLabel("Montant"), c);
        c.gridx = 1; c.gridy = 2; txtAmount = new JTextField(); txtAmount.setPreferredSize(new Dimension(240,32)); card.add(txtAmount, c);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT,12,0)); actions.setOpaque(false);
        btnCredit = new JButton("Cr\u00E9diter"); btnCredit.setOpaque(true); btnCredit.setContentAreaFilled(true); btnCredit.setBorderPainted(false); btnCredit.setBackground(new Color(76,175,80)); btnCredit.setForeground(Color.WHITE);
        btnDebit = new JButton("D\u00E9biter"); btnDebit.setOpaque(true); btnDebit.setContentAreaFilled(true); btnDebit.setBorderPainted(false); btnDebit.setBackground(new Color(229,57,53)); btnDebit.setForeground(Color.WHITE);
        actions.add(btnCredit); actions.add(btnDebit);
        c.gridx = 0; c.gridy = 3; c.gridwidth = 2; card.add(actions, c);

        wrapper.add(card, wc);
        add(wrapper, BorderLayout.CENTER);

        btnRefresh.addActionListener(e -> refreshBalance()); btnCredit.addActionListener(e -> performCredit()); btnDebit.addActionListener(e -> performDebit()); btnLogout.addActionListener(e -> performLogout());
    }
    public void refreshBalance() { Result<Integer> r = client.balance(); if (!r.isOk()) { lblBalance.setText("-"); JOptionPane.showMessageDialog(this, r.error(), "Erreur", JOptionPane.ERROR_MESSAGE); return; } lblBalance.setText(Formatters.amount(r.value())); txtAmount.setText(""); txtAmount.requestFocusInWindow(); }
    private int inputAmount() { try { return Integer.parseInt(txtAmount.getText()); } catch (Exception e) { throw new RuntimeException("Montant invalide"); } }
    private void performCredit() { try { int a = inputAmount(); Result<Void> r = client.credit(a); if (r.isOk()) { refreshBalance(); txtAmount.setText(""); txtAmount.requestFocusInWindow(); JOptionPane.showMessageDialog(this, "Cr\u00E9dit r\u00E9ussi"); } else { JOptionPane.showMessageDialog(this, r.error(), "Erreur", JOptionPane.ERROR_MESSAGE); } } catch (RuntimeException ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur", JOptionPane.WARNING_MESSAGE); } }
    private void performDebit() { try { int a = inputAmount(); Result<Void> r = client.debit(a); if (r.isOk()) { refreshBalance(); txtAmount.setText(""); txtAmount.requestFocusInWindow(); JOptionPane.showMessageDialog(this, "D\u00E9bit r\u00E9ussi"); } else { JOptionPane.showMessageDialog(this, r.error(), "Erreur", JOptionPane.ERROR_MESSAGE); } } catch (RuntimeException ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur", JOptionPane.WARNING_MESSAGE); } }
    private void performLogout() { client.logout(); listener.onLogout(); }
}
