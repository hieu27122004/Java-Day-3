package core;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class Money implements Comparable<Money> {
    public static final Money ZERO = new Money(BigDecimal.ZERO);
    private final BigDecimal amount;

    public Money(BigDecimal amount) {
        this.amount = amount.setScale(2, RoundingMode.HALF_UP);
    }
    public static Money of(double v){ return new Money(BigDecimal.valueOf(v)); }
    public BigDecimal asBig(){ return amount; }

    public Money plus(Money o){ return new Money(amount.add(o.amount)); }
    public Money minus(Money o){ return new Money(amount.subtract(o.amount)); }
    public Money times(double k){ return new Money(amount.multiply(BigDecimal.valueOf(k))); }

    public int compareTo(Money o){ return amount.compareTo(o.amount); }
    public boolean isNegative(){ return amount.signum() < 0; }

    @Override public String toString(){ return amount.toPlainString(); }
    @Override public boolean equals(Object o){ return (o instanceof Money m) && amount.equals(m.amount); }
    @Override public int hashCode(){ return Objects.hash(amount); }
}
