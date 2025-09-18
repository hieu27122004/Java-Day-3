package core;

import fee.FeePolicy;
import interest.InterestStrategy;

import java.util.*;

public abstract class Account {
    protected final String id = UUID.randomUUID().toString();
    protected final String accountNo;
    protected final List<Customer> owners = new ArrayList<>();
    protected final Set<String> authorized = new HashSet<>();

    protected Money balance = Money.ZERO;
    protected FeePolicy feePolicy;
    protected InterestStrategy interestStrategy;

    protected final List<Transaction> history = new ArrayList<>();

    protected Account(String accountNo, Collection<Customer> owners,
                      FeePolicy fee, InterestStrategy interest) {
        this.accountNo = accountNo; this.owners.addAll(owners);
        this.feePolicy = fee; this.interestStrategy = interest;
    }

    public String getId(){ return id; }
    public String getAccountNo(){ return accountNo; }
    public Money getBalance(){ return balance; }
    public List<Customer> getOwners(){ return Collections.unmodifiableList(owners); }
    public List<Transaction> getHistory(){ return Collections.unmodifiableList(history); }

    public void addAuthorizedUser(Customer c){ authorized.add(c.getId()); }
    public boolean isOwnerOrAuthorized(Customer c){
        return owners.stream().anyMatch(o -> o.getId().equals(c.getId())) || authorized.contains(c.getId());
    }

    public boolean allowsIncoming(){ return true; }
    public boolean allowsOutgoing(){ return true; }

    public void deposit(Money amount, String desc){
        if (amount.compareTo(Money.ZERO) <= 0) throw new IllegalArgumentException("Deposit must be positive");
        balance = balance.plus(amount);
        history.add(new Transaction(TransactionType.DEPOSIT, amount, desc, null, id, Map.of()));
    }

    public void withdraw(Money amount, String desc){
        validateWithdrawal(amount);
        balance = balance.minus(amount);
        history.add(new Transaction(TransactionType.WITHDRAW, amount, desc, id, null, Map.of()));
    }

    protected void validateWithdrawal(Money amount){
        if (amount.compareTo(Money.ZERO) <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (balance.minus(amount).isNegative()) throw new IllegalStateException("Insufficient funds");
    }

    protected void chargeFee(Money fee, String desc){
        if (fee.compareTo(Money.ZERO) > 0){
            balance = balance.minus(fee);
            history.add(new Transaction(TransactionType.FEE, fee, desc, id, null, Map.of("policy", feePolicy.name())));
        }
    }

    protected void creditInterest(Money interest, String desc){
        if (interest.compareTo(Money.ZERO) > 0){
            balance = balance.plus(interest);
            history.add(new Transaction(TransactionType.INTEREST, interest, desc, null, id, Map.of("strategy", interestStrategy.name())));
        }
    }

    public void monthEnd(){
        // phí -> lãi
        chargeFee(feePolicy.monthEndFee(this), "Monthly fee");
        creditInterest(interestStrategy.calculateMonthly(this), "Monthly interest");
        onMonthEnd();
    }

    protected void onMonthEnd(){ /* hook */ }
}
