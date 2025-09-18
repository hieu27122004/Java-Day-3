package core;

import fee.FeePolicy;
import interest.InterestStrategy;

import java.util.Collection;

public class SavingsAccount extends Account {
    private int withdrawalsThisMonth = 0;
    private final int freeWithdrawals;

    public SavingsAccount(String accountNo, Collection<Customer> owners,
                          FeePolicy fee, InterestStrategy interest,
                          int freeWithdrawals) {
        super(accountNo, owners, fee, interest);
        this.freeWithdrawals = freeWithdrawals;
    }

    @Override
    public void withdraw(Money amount, String desc) {
        super.withdraw(amount, desc);
        withdrawalsThisMonth++;
        if (withdrawalsThisMonth > freeWithdrawals) {
            chargeFee(Money.of(1), "Excess withdrawal fee");
        }
    }

    @Override
    protected void onMonthEnd() { withdrawalsThisMonth = 0; }
}
