package com.wallet.infrastructure;

import com.wallet.application.WalletClient;
import com.wallet.shared.Result;

import java.util.LinkedHashMap;
import java.util.Map;

public class MockWalletClient implements WalletClient {
    private static final class User { 
        final String username; 
        final String pin; 
        int balance; 
        User(String u, String p, int b) {
            username = u;
            pin = p;
            balance = b;
        } 
    }
    
    private final Map<String, User> users = new LinkedHashMap<>();
    private User current;
    
   public MockWalletClient() { 
        users.put("Giovanni", new User("Giovanni", "0000", 4200)); 
        users.put("Hajaina", new User("Hajaina", "1111", 3300)); 
        users.put("Ny Ranto", new User("Ny Ranto", "2222", 5000)); 
        users.put("Rica", new User("Rica", "3333", 3200)); 
        
    }
    
    public Result<Void> login(String username, String pin) { 
        User u = users.get(username); 
        if (u == null) return Result.error("Utilisateur inconnu"); 
        if (!u.pin.equals(pin)) return Result.error("PIN incorrect"); 
        current = u; 
        return Result.ok(null);
    }
    
    public Result<Void> logout() { 
        current = null; 
        return Result.ok(null);
    }
    
    public Result<Boolean> isAuthenticated() { 
        return Result.ok(current != null);
    }
    
    public Result<Integer> balance() { 
        if (current == null) return Result.error("Non authentifié"); 
        return Result.ok(current.balance);
    }
    
    public Result<Void> credit(int amount) { 
        if (current == null) return Result.error("Non authentifié"); 
        if (amount <= 0) return Result.error("Montant invalide"); 
        long nb = (long) current.balance + amount; 
        if (nb > Integer.MAX_VALUE) return Result.error("Débordement"); 
        current.balance = (int) nb; 
        return Result.ok(null);
    }
    
    public Result<Void> debit(int amount) { 
        if (current == null) return Result.error("Non authentifié"); 
        if (amount <= 0) return Result.error("Montant invalide"); 
        if (amount > current.balance) return Result.error("Solde insuffisant"); 
        current.balance -= amount; 
        return Result.ok(null);
    }
    
    @Override
    public String currentUsername() {
        return current != null ? current.username : null;
    }
    
    public String[] usernames() { 
        return users.keySet().toArray(new String[0]); 
    }
}