package service;

import core.Account;
import core.Transaction;

import java.time.format.DateTimeFormatter;

public class StatementService {
    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public String renderStatement(Account a){
        StringBuilder sb = new StringBuilder();
        sb.append("===== STATEMENT ").append(a.getAccountNo())
                .append(" [").append(a.getClass().getSimpleName()).append("]").append("\n");
        sb.append("Owners: ");
        a.getOwners().forEach(o -> sb.append(o.getName()).append(" "));
        sb.append("\nBalance: ").append(a.getBalance()).append("\n");
        sb.append("---- Transactions ----\n");
        for (Transaction t : a.getHistory()){
            sb.append(F.format(t.getTime())).append(" | ")
                    .append(t.getType()).append(" | ")
                    .append(t.getAmount()).append(" | ")
                    .append(t.getDescription()).append("\n");
        }
        sb.append("----------------------\n\n");
        return sb.toString();
    }
}
