package core;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public class Transaction {
    private final String id = UUID.randomUUID().toString();
    private final LocalDateTime time = LocalDateTime.now();
    private final TransactionType type;
    private final Money amount;
    private final String description;
    private final String fromAccount;
    private final String toAccount;
    private final Map<String,String> metadata;

    public Transaction(TransactionType type, Money amount, String description,
                       String fromAccount, String toAccount, Map<String,String> metadata) {
        this.type = type; this.amount = amount; this.description = description;
        this.fromAccount = fromAccount; this.toAccount = toAccount;
        this.metadata = (metadata == null) ? Map.of() : Map.copyOf(metadata);
    }

    public String getId(){ return id; }
    public LocalDateTime getTime(){ return time; }
    public TransactionType getType(){ return type; }
    public Money getAmount(){ return amount; }
    public String getDescription(){ return description; }
    public String getFromAccount(){ return fromAccount; }
    public String getToAccount(){ return toAccount; }
    public Map<String,String> getMetadata(){ return metadata; }
}
