package fee;

import core.Account;
import core.Money;

public class CreditCardLateFee implements FeePolicy {
    private final Money fee;
    public CreditCardLateFee(Money fee){ this.fee = fee; }
    public Money lateFee(){ return fee; }
    @Override public Money monthEndFee(Account account) { return Money.ZERO; } // áp riêng trong CC
}
