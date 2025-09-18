package fraud;

import core.Account;
import core.Money;

public class AmountSpikeDetector implements FraudDetector {
    private final double multiplier;
    private final Money hardThreshold;

    public AmountSpikeDetector(double multiplier, Money hardThreshold){
        this.multiplier = multiplier;
        this.hardThreshold = hardThreshold;
    }

    @Override
    public void check(Account source, Account target, Money amount, String description) {
        if (amount.compareTo(hardThreshold) > 0) {
            throw new RuntimeException("FRAUD_FLAG: Amount spike over " + hardThreshold);
        }
    }
}
