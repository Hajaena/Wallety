package com.wallet.infrastructure;

import com.wallet.application.WalletClient;
import com.wallet.shared.Result;

import javax.smartcardio.*;
import java.util.List;

public class SmartcardWalletClient implements WalletClient {
    private CardChannel channel;
    private final byte CLA = (byte) 0xC0;
    private final byte INS_VERIFY_PIN = (byte) 0x10;
    private final byte INS_GET_BALANCE = (byte) 0x20;
    private final byte INS_CREDIT = (byte) 0x30;
    private final byte INS_DEBIT = (byte) 0x40;
    private boolean authenticated = false;
    
    public SmartcardWalletClient() {
        try {
            TerminalFactory f = TerminalFactory.getDefault();
            List<CardTerminal> ts = f.terminals().list();
            if (ts.isEmpty()) {
                channel = null;
                return;
            }
            CardTerminal t = ts.get(0);
            Card c = t.connect("*");
            channel = c.getBasicChannel();
            byte[] aid = new byte[]{(byte) 0x11, (byte) 0x22, (byte) 0x33, (byte) 0x44, (byte) 0x55, (byte) 0x66};
            ResponseAPDU r = channel.transmit(new CommandAPDU(0x00, 0xA4, 0x04, 0x00, aid));
            if (r.getSW() != 0x9000) channel = null;
        } catch (Exception e) {
            channel = null;
        }
    }
    
    private boolean ready() {
        return channel != null;
    }
    
    public Result<Void> login(String username, String pin) {
        if (!ready()) return Result.error("Aucun canal");
        try {
            byte[] d = pin.getBytes();
            ResponseAPDU r = channel.transmit(new CommandAPDU(CLA, INS_VERIFY_PIN, 0, 0, d));
            if (r.getSW() == 0x9000) {
                authenticated = true;
                return Result.ok(null);
            }
            authenticated = false;
            return Result.error("PIN incorrect");
        } catch (Exception e) {
            authenticated = false;
            return Result.error("Erreur");
        }
    }
    
    public Result<Void> logout() {
        authenticated = false;
        return Result.ok(null);
    }
    
    public Result<Boolean> isAuthenticated() {
        return Result.ok(authenticated);
    }
    
    public Result<Integer> balance() {
        if (!ready()) return Result.error("Aucun canal");
        if (!authenticated) return Result.error("Non authentifié");
        try {
            ResponseAPDU r = channel.transmit(new CommandAPDU(CLA, INS_GET_BALANCE, 0, 0, 0x02));
            if (r.getSW() == 0x9000) {
                byte[] d = r.getData();
                int v = ((d[0] & 0xFF) << 8) | (d[1] & 0xFF);
                return Result.ok(v);
            }
            return Result.error("Lecture solde");
        } catch (Exception e) {
            return Result.error("Erreur");
        }
    }
    
    public Result<Void> credit(int amount) {
        if (!ready()) return Result.error("Aucun canal");
        if (!authenticated) return Result.error("Non authentifié");
        if (amount <= 0) return Result.error("Montant invalide");
        try {
            ResponseAPDU rb = channel.transmit(new CommandAPDU(CLA, INS_GET_BALANCE, 0, 0, 0x02));
            if (rb.getSW() != 0x9000) return Result.error("Lecture solde");
            byte[] bd = rb.getData();
            int bal = ((bd[0] & 0xFF) << 8) | (bd[1] & 0xFF);
            int max = 32767;
            if (bal + amount > max) return Result.error("Limite carte 32767");
            int chunk = Math.min(amount, 32767);
            byte[] d = new byte[]{(byte) (chunk >> 8), (byte) (chunk & 0xFF)};
            ResponseAPDU r = channel.transmit(new CommandAPDU(CLA, INS_CREDIT, 0, 0, d));
            if (r.getSW() == 0x9000) return Result.ok(null);
            return Result.error("Crédit refusé");
        } catch (Exception e) {
            return Result.error("Erreur");
        }
    }
    
    public Result<Void> debit(int amount) {
        if (!ready()) return Result.error("Aucun canal");
        if (!authenticated) return Result.error("Non authentifié");
        if (amount <= 0) return Result.error("Montant invalide");
        try {
            int left = amount;
            while (left > 0) {
                int chunk = Math.min(left, 32767);
                byte[] d = new byte[]{(byte) (chunk >> 8), (byte) (chunk & 0xFF)};
                ResponseAPDU r = channel.transmit(new CommandAPDU(CLA, INS_DEBIT, 0, 0, d));
                if (r.getSW() != 0x9000) return Result.error("Débit refusé");
                left -= chunk;
            }
            return Result.ok(null);
        } catch (Exception e) {
            return Result.error("Erreur");
        }
    }
    
    @Override
    public String currentUsername() {
        return authenticated ? "Carte à puce" : null;
    }
}