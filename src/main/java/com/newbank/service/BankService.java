package com.newbank.service;

import com.newbank.model.UserAccount;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BankService {
    private static BankService instance;
    private Map<String, UserAccount> accounts;

    private BankService() {
        accounts = new ConcurrentHashMap<>();
        // Add some sample accounts
        accounts.put("user1", new UserAccount("user1", "pass1", 1000.0));
        accounts.put("user2", new UserAccount("user2", "pass2", 2000.0));
    }

    public static synchronized BankService getInstance() {
        if (instance == null) {
            instance = new BankService();
        }
        return instance;
    }

    public UserAccount authenticate(String username, String password) {
        UserAccount account = accounts.get(username);
        if (account != null && account.getPassword().equals(password)) {
            return account;
        }
        return null;
    }

    public UserAccount getAccount(String username) {
        return accounts.get(username);
    }

    public void deposit(String username, double amount) {
        UserAccount account = accounts.get(username);
        if (account != null) {
            account.deposit(amount);
        }
    }

    public boolean withdraw(String username, double amount) {
        UserAccount account = accounts.get(username);
        if (account != null) {
            return account.withdraw(amount);
        }
        return false;
    }
}
