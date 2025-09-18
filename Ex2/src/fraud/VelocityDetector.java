package fraud;

import core.Account;
import core.Money;

import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;

public class VelocityDetector implements FraudDetector {
    private final int maxTx;
    private final int windowSeconds;
    private final Deque<Long> timestamps = new ArrayDeque<>();

    public VelocityDetector(int maxTx, int windowSeconds) {
        this.maxTx = maxTx; this.windowSeconds = windowSeconds;
    }

    @Override
    public void check(Account source, Account target, Money amount, String description) {
        long now = Instant.now().getEpochSecond();
        timestamps.addLast(now);
        while (!timestamps.isEmpty() && now - timestamps.peekFirst() > windowSeconds) {
            timestamps.removeFirst();
        }
        if (timestamps.size() > maxTx) {
            throw new RuntimeException("FRAUD_FLAG: Too many transactions in short time");
        }
    }
}
