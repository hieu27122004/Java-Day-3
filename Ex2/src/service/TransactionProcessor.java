package service;

import core.*;
import fraud.FraudDetector;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionProcessor {
    private final InMemoryAccountRepository repo;
    private final List<FraudDetector> detectors;

    public TransactionProcessor(InMemoryAccountRepository repo, List<FraudDetector> detectors) {
        this.repo = repo;
        this.detectors = detectors;
    }

    private Map<String, String> runFraud(Account src, Account dst, Money amount, String desc) {
        Map<String, String> meta = new HashMap<>();
        for (FraudDetector d : detectors) {
            try {
                d.check(src, dst, amount, desc);
            } catch (RuntimeException e) {
                meta.put("fraud", "true");
                meta.put("detector", d.name());
                meta.put("reason", e.getMessage());
            }
        }
        return meta;
    }

    public void deposit(String toNo, Money amount, String desc) {
        Account to = repo.findByAccountNo(toNo);
        Map<String, String> meta = runFraud(null, to, amount, desc);

        // Nếu có flag fraud, nối thông tin vào description
        String realDesc = desc;
        if (!meta.isEmpty()) realDesc = desc + " [FRAUD: " + meta + "]";
        to.deposit(amount, realDesc);
    }

    public void withdraw(String fromNo, Money amount, String desc) {
        Account from = repo.findByAccountNo(fromNo);
        Map<String, String> meta = runFraud(from, null, amount, desc);

        String realDesc = desc;
        if (!meta.isEmpty()) realDesc = desc + " [FRAUD: " + meta + "]";
        from.withdraw(amount, realDesc);
    }

    public void transfer(String fromNo, String toNo, Money amount, String desc) {
        if (fromNo.equals(toNo)) throw new IllegalArgumentException("Same account");
        Account from = repo.findByAccountNo(fromNo);
        Account to = repo.findByAccountNo(toNo);

        Map<String, String> meta = runFraud(from, to, amount, desc);

        String realDesc = desc;
        if (!meta.isEmpty()) realDesc = desc + " [FRAUD: " + meta + "]";

        from.withdraw(amount, "Transfer to " + to.getAccountNo() + " - " + realDesc);
        to.deposit(amount, "Transfer from " + from.getAccountNo() + " - " + realDesc);
    }

    public void purchase(String ccNo, Money amount, String desc) {
        Account a = repo.findByAccountNo(ccNo);
        if (!(a instanceof CreditCardAccount cc)) throw new IllegalStateException("Not a credit card");
        Map<String, String> meta = runFraud(cc, null, amount, desc);

        String realDesc = desc;
        if (!meta.isEmpty()) realDesc = desc + " [FRAUD: " + meta + "]";
        cc.purchase(amount, realDesc);
    }

    public void payment(String ccNo, Money amount, String desc) {
        Account a = repo.findByAccountNo(ccNo);
        if (!(a instanceof CreditCardAccount cc)) throw new IllegalStateException("Not a credit card");
        cc.payment(amount, desc);
    }
}
