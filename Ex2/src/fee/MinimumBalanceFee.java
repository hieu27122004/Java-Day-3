package fee;

import core.Account;
import core.Money;

public class MinimumBalanceFee implements FeePolicy {
    private final Money threshold;
    private final Money fee;

    public MinimumBalanceFee(Money threshold, Money fee) {
        this.threshold = threshold; this.fee = fee;
    }

    @Override
    public Money monthEndFee(Account account) {
        return account.getBalance().compareTo(threshold) < 0 ? fee : Money.ZERO;
    }
}
