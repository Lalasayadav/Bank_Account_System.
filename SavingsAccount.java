public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, String holderName, double initialBalance) {
        super(accountNumber, holderName, initialBalance, "Savings");
        this.interestRate = 0.04; // 4% annual interest
    }

    public void applyInterest() {
        double interest = getBalance() * interestRate;
        deposit(interest);
        System.out.println("✓ Interest applied at 4% | Interest Amount: ₹" + String.format("%.2f", interest));
    }
}
