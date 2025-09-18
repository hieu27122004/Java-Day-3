package interest;

import core.Account;
import core.CreditCardAccount;
import core.Money;

public class SimpleDailyInterest implements InterestStrategy {
    private final double apr; // annual percentage rate, ví dụ 0.18 = 18%/năm

    public SimpleDailyInterest(double apr){ this.apr = apr; }

    @Override
    public Money calculateMonthly(Account account) {
        // daily simple interest ~ APR/12 (đơn giản cho demo)
        double monthlyRate = apr / 12.0;
        if (account instanceof CreditCardAccount) {
            if (account.getBalance().compareTo(Money.ZERO) > 0) {
                return account.getBalance().times(monthlyRate);
            }
            return Money.ZERO;
        }
        return (account.getBalance().compareTo(Money.ZERO) > 0)
                ? account.getBalance().times(monthlyRate)
                : Money.ZERO;
    }
}
