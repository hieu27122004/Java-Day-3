package interest;

import core.Account;
import core.Money;

public interface InterestStrategy {
    Money calculateMonthly(Account account);
    default String name(){ return getClass().getSimpleName(); }
}
