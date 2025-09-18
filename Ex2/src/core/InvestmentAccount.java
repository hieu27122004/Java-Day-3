package core;

import fee.FeePolicy;
import interest.InterestStrategy;

import java.util.Collection;

public class InvestmentAccount extends Account {
    public InvestmentAccount(String accountNo, Collection<Customer> owners,
                             FeePolicy fee, InterestStrategy interest) {
        super(accountNo, owners, fee, interest);
    }
}
