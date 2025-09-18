package interest;

import core.Account;
import core.Money;

public class MonthlyCompoundInterest implements InterestStrategy {
    private final double apr; // ví dụ 0.06 = 6%/năm

    public MonthlyCompoundInterest(double apr){ this.apr = apr; }

    @Override
    public Money calculateMonthly(Account account) {
        double monthlyRate = apr / 12.0;
        return (account.getBalance().compareTo(Money.ZERO) > 0)
                ? account.getBalance().times(monthlyRate)
                : Money.ZERO;
    }
}
