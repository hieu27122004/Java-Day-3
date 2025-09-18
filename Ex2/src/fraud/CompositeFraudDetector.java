package fraud;

import core.Account;
import core.Money;

import java.util.List;

public class CompositeFraudDetector implements FraudDetector {
    private final List<FraudDetector> detectors;

    public CompositeFraudDetector(List<FraudDetector> detectors) {
        this.detectors = detectors;
    }

    @Override
    public void check(Account source, Account target, Money amount, String description) {
        for (FraudDetector d : detectors) d.check(source, target, amount, description);
    }
}
