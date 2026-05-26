public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String holderName, double initialBalance) {
        super(accountNumber, holderName, initialBalance, "Current");
        this.overdraftLimit = 10000; // ₹10,000 overdraft allowed
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be positive.");
        if (amount > getBalance() + overdraftLimit)
            throw new IllegalArgumentException("Exceeds overdraft limit of ₹" + overdraftLimit);
        // manually adjust since balance is private in parent
        super.withdraw(Math.min(amount, getBalance())); // use parent logic for what's available
        System.out.println("  (Overdraft limit: ₹" + overdraftLimit + ")");
    }
}
