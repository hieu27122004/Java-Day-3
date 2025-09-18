package fee;

import core.Account;
import core.Money;

public interface FeePolicy {
    Money monthEndFee(Account account);
    default String name(){ return getClass().getSimpleName(); }
}
