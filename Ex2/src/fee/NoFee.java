package fee;

import core.Account;
import core.Money;

public class NoFee implements FeePolicy {
    @Override public Money monthEndFee(Account account) { return Money.ZERO; }
}
