package com.wallet.ui;

import com.wallet.application.WalletClient;
import com.wallet.shared.Formatters;
import com.wallet.shared.Result;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class WalletPanel extends JPanel {
    public interface Listener {
        void onLogout();
    }

    private final WalletClient client;
    private final Listener listener;
    
    private JLabel lblTitle;
    private JLabel lblBalance;
    private JTextField txtAmount;
    private JButton btnCredit;
    private JButton btnDebit;
    private JButton btnRefresh;
    private JButton btnLogout;

    public WalletPanel(WalletClient client, Listener listener) {
        this.client = client;
        this.listener = listener;
        init();
    }

    private void init() {
        setLayout(new BorderLayout());
        setBackground(AppTheme.BACKGROUND);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.PRIMARY);
        header.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Récupérer le nom d'utilisateur du client
        String username = client.currentUsername();
        String titleText = username != null && !username.isEmpty() 
    ? "Wallety - " + username 
    : "Wallety";
        
        lblTitle = new JLabel(titleText);
        lblTitle.setIcon(IconFactory.createCardIcon(28, Color.WHITE));
        lblTitle.setFont(AppTheme.FONT_TITLE);
        lblTitle.setForeground(Color.WHITE);
        header.add(lblTitle, BorderLayout.WEST);
        
        btnLogout = AppTheme.createButton("Déconnexion", AppTheme.DANGER, AppTheme.DANGER_HOVER);
        btnLogout.setPreferredSize(new Dimension(140, 40));
        btnLogout.addActionListener(e -> performLogout());
        header.add(btnLogout, BorderLayout.EAST);
        
        add(header, BorderLayout.NORTH);

        // Contenu principal
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(30, 50, 30, 50));
        
        // Carte du solde
        JPanel balanceCard = createBalanceCard();
        balanceCard.setMaximumSize(new Dimension(600, 250));
        balanceCard.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(balanceCard);
        
        content.add(Box.createVerticalStrut(30));
        
        // Carte des transactions
        JPanel transactionCard = createTransactionCard();
        transactionCard.setMaximumSize(new Dimension(600, 300));
        transactionCard.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(transactionCard);
        
        content.add(Box.createVerticalGlue());
        
        add(content, BorderLayout.CENTER);
    }

    private JPanel createBalanceCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(AppTheme.BORDER, 1),
            new EmptyBorder(30, 40, 30, 40)
        ));
        
        // Header avec bouton refresh
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        
        JLabel lblTitle = new JLabel("Solde disponible");
        lblTitle.setFont(AppTheme.FONT_HEADING);
        lblTitle.setForeground(AppTheme.TEXT_PRIMARY);
        headerPanel.add(lblTitle, BorderLayout.WEST);
        
        btnRefresh = AppTheme.createButton("Actualiser", AppTheme.PRIMARY, AppTheme.PRIMARY_HOVER);
        btnRefresh.setIcon(IconFactory.createRefreshIcon(16, Color.WHITE));
        btnRefresh.setPreferredSize(new Dimension(140, 38));
        btnRefresh.addActionListener(e -> refreshBalance());
        headerPanel.add(btnRefresh, BorderLayout.EAST);
        
        card.add(headerPanel);
        card.add(Box.createVerticalStrut(20));
        
        // Solde
        lblBalance = new JLabel("-");
        lblBalance.setFont(AppTheme.FONT_LARGE);
        lblBalance.setForeground(AppTheme.PRIMARY);
        lblBalance.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(lblBalance);
        
        card.add(Box.createVerticalStrut(15));
        
        // Statut
        JLabel status = new JLabel("● Compte actif");
        status.setFont(AppTheme.FONT_BODY);
        status.setForeground(AppTheme.SUCCESS);
        status.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(status);
        
        return card;
    }

    private JPanel createTransactionCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(AppTheme.BORDER, 1),
            new EmptyBorder(30, 40, 30, 40)
        ));
        
        // Titre
        JLabel title = new JLabel("Effectuer une transaction");
        title.setIcon(IconFactory.createMoneyIcon(20, AppTheme.PRIMARY));
        title.setFont(AppTheme.FONT_HEADING);
        title.setForeground(AppTheme.TEXT_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(title);
        
        card.add(Box.createVerticalStrut(25));
        
        // Champ montant
        JLabel lblAmount = new JLabel("Montant (Ar)");
        lblAmount.setFont(AppTheme.FONT_BODY_BOLD);
        lblAmount.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(lblAmount);
        
        card.add(Box.createVerticalStrut(10));
        
        txtAmount = new JTextField();
        AppTheme.styleTextField(txtAmount);
        txtAmount.setMaximumSize(new Dimension(300, 40));
        txtAmount.setPreferredSize(new Dimension(300, 40));
        txtAmount.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtAmount.setHorizontalAlignment(JTextField.CENTER);
        card.add(txtAmount);
        
        card.add(Box.createVerticalStrut(25));
        
        // Boutons d'action
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        
        btnCredit = AppTheme.createButton("Créditer", AppTheme.SUCCESS, AppTheme.SUCCESS_HOVER);
        btnCredit.setIcon(IconFactory.createPlusIcon(10, Color.WHITE));
        btnCredit.setPreferredSize(new Dimension(150, 45));
        btnCredit.addActionListener(e -> performCredit());
        buttonPanel.add(btnCredit);
        
        btnDebit = AppTheme.createButton("Débiter", AppTheme.DANGER, AppTheme.DANGER_HOVER);
        btnDebit.setIcon(IconFactory.createMinusIcon(10, Color.WHITE));
        btnDebit.setPreferredSize(new Dimension(150, 45));
        btnDebit.addActionListener(e -> performDebit());
        buttonPanel.add(btnDebit);
        
        card.add(buttonPanel);
        
        return card;
    }

    public void refreshBalance() {
        // Mettre à jour le titre avec le nom d'utilisateur
        String username = client.currentUsername();
        String titleText = username != null && !username.isEmpty() 
            ? "Mon Porte-monnaie - " + username 
            : "Mon Porte-monnaie";
        lblTitle.setText(titleText);
        
        Result<Integer> r = client.balance();
        
        if (!r.isOk()) {
            lblBalance.setText("-");
            JOptionPane.showMessageDialog(
                this,
                r.error(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        
        lblBalance.setText(Formatters.amount(r.value()));
        txtAmount.setText("");
        txtAmount.requestFocus();
    }

    private int inputAmount() {
        String text = txtAmount.getText().trim();
        if (text.isEmpty()) {
            throw new RuntimeException("Veuillez entrer un montant");
        }
        
        try {
            int amount = Integer.parseInt(text);
            if (amount <= 0) {
                throw new RuntimeException("Le montant doit être positif");
            }
            return amount;
        } catch (NumberFormatException e) {
            throw new RuntimeException("Montant invalide");
        }
    }

    private void performCredit() {
        try {
            int amount = inputAmount();
            Result<Void> r = client.credit(amount);
            
            if (r.isOk()) {
                refreshBalance();
                JOptionPane.showMessageDialog(
                    this,
                    "Crédit de " + Formatters.amount(amount) + " effectué avec succès",
                    "Succès",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    r.error(),
                    "Erreur de crédit",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Attention",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void performDebit() {
        try {
            int amount = inputAmount();
            
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Confirmer le débit de " + Formatters.amount(amount) + " ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            
            Result<Void> r = client.debit(amount);
            
            if (r.isOk()) {
                refreshBalance();
                JOptionPane.showMessageDialog(
                    this,
                    "Débit de " + Formatters.amount(amount) + " effectué avec succès",
                    "Succès",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    r.error(),
                    "Erreur de débit",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Attention",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void performLogout() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Voulez-vous vraiment vous déconnecter ?",
            "Déconnexion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            client.logout();
            listener.onLogout();
        }
    }
}