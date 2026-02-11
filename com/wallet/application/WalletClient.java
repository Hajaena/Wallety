package com.wallet.application;

import com.wallet.shared.Result;

public interface WalletClient {
    Result<Void> login(String username, String pin);
    Result<Void> logout();
    Result<Boolean> isAuthenticated();
    Result<Integer> balance();
    Result<Void> credit(int amount);
    Result<Void> debit(int amount);
    
    /**
     * Retourne le nom d'utilisateur de l'utilisateur actuellement connecté
     * @return Le nom d'utilisateur ou null si non connecté
     */
    String currentUsername();
}