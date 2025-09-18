package fee;

import core.Account;
import core.Money;

public class FlatFee implements FeePolicy {
    private final Money fee;
    public FlatFee(Money fee){ this.fee = fee; }
    @Override public Money monthEndFee(Account account) { return fee; }
}
