package interest;

import core.Account;
import core.Money;

public class NoInterest implements InterestStrategy {
    @Override public Money calculateMonthly(Account account) { return Money.ZERO; }
}
