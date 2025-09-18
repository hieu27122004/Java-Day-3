package fee;

import core.Account;
import core.Money;

public class OverdraftFee implements FeePolicy {
    private final Money fee;
    public OverdraftFee(Money fee){ this.fee = fee; }

    @Override
    public Money monthEndFee(Account account) {
        return account.getBalance().isNegative() ? fee : Money.ZERO;
    }
}
