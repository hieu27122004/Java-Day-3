package core;

import fee.FeePolicy;
import interest.InterestStrategy;

import java.util.Collection;

public class CheckingAccount extends Account {
    private final boolean allowOverdraft;
    private final Money overdraftLimit;

    public CheckingAccount(String accountNo, Collection<Customer> owners,
                           FeePolicy fee, InterestStrategy interest,
                           boolean allowOverdraft, Money overdraftLimit) {
        super(accountNo, owners, fee, interest);
        this.allowOverdraft = allowOverdraft;
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    protected void validateWithdrawal(Money amount) {
        if (amount.compareTo(Money.ZERO) <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (!allowOverdraft) {
            if (balance.minus(amount).isNegative()) throw new IllegalStateException("Insufficient funds");
        } else {
            Money after = balance.minus(amount);
            if (after.asBig().compareTo(overdraftLimit.asBig().negate()) < 0)
                throw new IllegalStateException("Exceeds overdraft limit");
        }
    }
}
