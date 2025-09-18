package fraud;

import core.Account;
import core.Money;

public interface FraudDetector {
    void check(Account source, Account target, Money amount, String description);
    default String name(){ return getClass().getSimpleName(); }
}
