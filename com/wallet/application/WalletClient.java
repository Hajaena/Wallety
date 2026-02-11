package com.wallet.application;

import com.wallet.shared.Result;

public interface WalletClient {
    Result<Void> login(String username, String pin);
    Result<Void> logout();
    Result<Boolean> isAuthenticated();
    Result<Integer> balance();
    Result<Void> credit(int amount);
    Result<Void> debit(int amount);
}
