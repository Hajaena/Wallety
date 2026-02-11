package com.wallet.infrastructure;

import com.wallet.application.WalletClient;
import com.wallet.shared.Result;

import java.util.LinkedHashMap;
import java.util.Map;

public class MockWalletClient implements WalletClient {
    private static final class User { final String username; final String pin; int balance; User(String u, String p, int b){username=u;pin=p;balance=b;} }
    private final Map<String, User> users = new LinkedHashMap<>();
    private User current;
    public MockWalletClient() { users.put("alice", new User("alice","1111",5000)); users.put("bob", new User("bob","2222",1200)); users.put("charlie", new User("charlie","3333",0)); }
    public Result<Void> login(String username, String pin) { User u = users.get(username); if (u==null) return Result.error("Utilisateur inconnu"); if (!u.pin.equals(pin)) return Result.error("PIN incorrect"); current=u; return Result.ok(null);}    
    public Result<Void> logout() { current=null; return Result.ok(null);}    
    public Result<Boolean> isAuthenticated() { return Result.ok(current!=null);}    
    public Result<Integer> balance() { if (current==null) return Result.error("Non authentifié"); return Result.ok(current.balance);}    
    public Result<Void> credit(int amount) { if (current==null) return Result.error("Non authentifié"); if (amount<=0) return Result.error("Montant invalide"); long nb=(long)current.balance + amount; if(nb>Integer.MAX_VALUE) return Result.error("Débordement"); current.balance=(int)nb; return Result.ok(null);}    
    public Result<Void> debit(int amount) { if (current==null) return Result.error("Non authentifié"); if (amount<=0) return Result.error("Montant invalide"); if(amount>current.balance) return Result.error("Solde insuffisant"); current.balance-=amount; return Result.ok(null);}    
    public String[] usernames() { return users.keySet().toArray(new String[0]); }
}
