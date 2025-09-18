import core.*;
import fee.*;
import fraud.*;
import interest.*;
import service.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Customers
        Customer Tran = new Customer("Tran");
        Customer Trung   = new Customer("Trung");
        Customer Hieu = new Customer("Hieu");

        // Repo + Services
        InMemoryAccountRepository repo = new InMemoryAccountRepository();

        var detectors = List.of(
                new AmountSpikeDetector(5.0, core.Money.of(500)),
                new VelocityDetector(5, 60)
        );

        TransactionProcessor tp = new TransactionProcessor(repo, detectors);
        StatementService ss     = new StatementService();

        // Accounts
        Account chk = new CheckingAccount(
                "CHK-001",
                List.of(Tran, Trung),
                new MinimumBalanceFee(Money.of(500), Money.of(10)),
                new NoInterest(),
                true, Money.of(300)
        );
        chk.addAuthorizedUser(Hieu);

        Account sav = new SavingsAccount(
                "SAV-001",
                List.of(Tran),
                new NoFee(),
                new MonthlyCompoundInterest(0.06), // 6%/năm, gộp tháng
                3 // 3 lần rút miễn phí/tháng
        );

        Account cc = new CreditCardAccount(
                "CC-001",
                List.of(Trung),
                new CreditCardLateFee(Money.of(15)),
                new SimpleDailyInterest(0.18),     // 18%/năm tính daily
                Money.of(4000)                     // tăng hạn mức lên 4000
        );

        Account inv = new InvestmentAccount(
                "INV-001",
                List.of(Tran, Trung),
                new FlatFee(Money.of(2)),
                new MonthlyCompoundInterest(0.08)  // 8%/năm
        );

        // Save
        repo.save(chk); repo.save(sav); repo.save(cc); repo.save(inv);

        // Demo transactions
        tp.deposit("CHK-001", Money.of(1200), "Payroll");
        tp.transfer("CHK-001", "SAV-001", Money.of(400), "Move to saving");
        tp.deposit("INV-001", Money.of(1000), "Invest seed");

        // Savings withdraw > free times -> fee
        tp.withdraw("SAV-001", Money.of(100), "Withdraw #1");
        tp.withdraw("SAV-001", Money.of(100), "Withdraw #2");
        tp.withdraw("SAV-001", Money.of(100), "Withdraw #3");
        tp.withdraw("SAV-001", Money.of(100), "Withdraw #4 (excess)");

        // Checking overdraft
        tp.withdraw("CHK-001", Money.of(1100), "Big withdraw OD");

        tp.purchase("CC-001", Money.of(200), "Bag");
        tp.purchase("CC-001", Money.of(1500), "Monitor");
        tp.purchase("CC-001", Money.of(1800), "Big buy");
        tp.payment("CC-001", Money.of(600), "Card payment");

        chk.monthEnd(); sav.monthEnd(); cc.monthEnd(); inv.monthEnd();

        System.out.println(ss.renderStatement(chk));
        System.out.println(ss.renderStatement(sav));
        System.out.println(ss.renderStatement(cc));
        System.out.println(ss.renderStatement(inv));
    }
}
