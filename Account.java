public class Account {
    private String accountNumber;
    private String holderName;
    private double balance;
    private String accountType;

    public Account(String accountNumber, String holderName, double initialBalance, String accountType) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialBalance;
        this.accountType = accountType;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit amount must be positive.");
        balance += amount;
        System.out.println("✓ Deposited ₹" + amount + " | New Balance: ₹" + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be positive.");
        if (amount > balance) throw new IllegalArgumentException("Insufficient balance.");
        balance -= amount;
        System.out.println("✓ Withdrawn ₹" + amount + " | New Balance: ₹" + balance);
    }

    public void transfer(Account target, double amount) {
        this.withdraw(amount);
        target.deposit(amount);
        System.out.println("✓ Transferred ₹" + amount + " to " + target.getHolderName());
    }

    public void printStatement() {
        System.out.println("============================");
        System.out.println("  Account Statement");
        System.out.println("============================");
        System.out.println("  Name    : " + holderName);
        System.out.println("  Acc No  : " + accountNumber);
        System.out.println("  Type    : " + accountType);
        System.out.println("  Balance : ₹" + balance);
        System.out.println("============================");
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName()    { return holderName; }
    public double getBalance()       { return balance; }
    public String getAccountType()   { return accountType; }
}
