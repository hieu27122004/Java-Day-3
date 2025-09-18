package service;

import core.Account;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class InMemoryAccountRepository {
    private final Map<String, Account> byNo = new HashMap<>();

    public void save(Account a){ byNo.put(a.getAccountNo(), a); }
    public void saveAll(Iterable<Account> list){ for (Account a : list) save(a); }

    public Account findByAccountNo(String no){
        Account a = byNo.get(no);
        if (a == null) throw new NoSuchElementException("Account not found: " + no);
        return a;
    }
}
