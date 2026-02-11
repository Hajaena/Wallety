package com.wallet.app;

import com.wallet.application.WalletClient;
import com.wallet.infrastructure.MockWalletClient;
import com.wallet.ui.WalletFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            WalletClient client = new MockWalletClient();
            new WalletFrame(client).setVisible(true);
        });
    }
}
