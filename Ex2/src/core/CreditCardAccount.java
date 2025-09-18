package core;

import fee.CreditCardLateFee;
import fee.FeePolicy;
import interest.InterestStrategy;

import java.util.Collection;
import java.util.Map;

public class CreditCardAccount extends Account {
    private final Money creditLimit;
    private boolean paymentLateThisCycle = false;

    public CreditCardAccount(String accountNo, Collection<Customer> owners,
                             FeePolicy fee, InterestStrategy interest, Money creditLimit) {
        super(accountNo, owners, fee, interest);
        this.creditLimit = creditLimit;
        this.balance = Money.ZERO; // dương = nợ
    }

    public Money getAvailableCredit(){
        return new Money(creditLimit.asBig().subtract(balance.asBig()));
    }

    public void purchase(Money amount, String desc){
        if (amount.compareTo(Money.ZERO) <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (getAvailableCredit().compareTo(amount) < 0) throw new IllegalStateException("Over credit limit");
        balance = balance.plus(amount); // tăng nợ
        history.add(new Transaction(TransactionType.PURCHASE, amount, desc, id, null, Map.of()));
    }

    public void payment(Money amount, String desc){
        if (amount.compareTo(Money.ZERO) <= 0) throw new IllegalArgumentException("Amount must be positive");
        balance = balance.minus(amount); // giảm nợ
        history.add(new Transaction(TransactionType.PAYMENT, amount, desc, null, id, Map.of()));
        paymentLateThisCycle = false;
    }

    @Override
    public void monthEnd() {
        // phí trễ hạn
        if (paymentLateThisCycle && (feePolicy instanceof CreditCardLateFee c)) {
            chargeFee(c.lateFee(), "Late payment fee");
        }
        creditInterest(interestStrategy.calculateMonthly(this), "Monthly interest on debt");
        onMonthEnd();
    }

    @Override
    protected void onMonthEnd() { paymentLateThisCycle = false; }
}
