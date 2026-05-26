import java.util.HashMap;
import java.util.Map;

public class Bank {
    private String bankName;
    private Map<String, Account> accounts = new HashMap<>();
    private int accountCounter = 1001;

    public Bank(String bankName) {
        this.bankName = bankName;
    }

    public Account createSavingsAccount(String holderName, double initialDeposit) {
        String accNo = "SAV" + accountCounter++;
        Account acc = new SavingsAccount(accNo, holderName, initialDeposit);
        accounts.put(accNo, acc);
        System.out.println("✓ Savings account created for " + holderName + " | Acc No: " + accNo);
        return acc;
    }

    public Account createCurrentAccount(String holderName, double initialDeposit) {
        String accNo = "CUR" + accountCounter++;
        Account acc = new CurrentAccount(accNo, holderName, initialDeposit);
        accounts.put(accNo, acc);
        System.out.println("✓ Current account created for " + holderName + " | Acc No: " + accNo);
        return acc;
    }

    public Account findAccount(String accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc == null) throw new IllegalArgumentException("Account not found: " + accountNumber);
        return acc;
    }

    public void listAllAccounts() {
        System.out.println("\n========== " + bankName + " — All Accounts ==========");
        if (accounts.isEmpty()) {
            System.out.println("  No accounts found.");
        } else {
            for (Account acc : accounts.values()) {
                System.out.println("  " + acc.getAccountNumber() + " | " + acc.getHolderName()
                        + " | " + acc.getAccountType() + " | ₹" + acc.getBalance());
            }
        }
        System.out.println("==============================================\n");
    }
}
