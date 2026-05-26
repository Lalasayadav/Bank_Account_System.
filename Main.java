public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("Java National Bank");

        System.out.println("\n========== Welcome to Java National Bank ==========\n");

        // Create accounts
        SavingsAccount alice = (SavingsAccount) bank.createSavingsAccount("Alice", 50000);
        SavingsAccount bob   = (SavingsAccount) bank.createSavingsAccount("Bob", 30000);
        Account corp         = bank.createCurrentAccount("TechCorp Ltd", 100000);

        System.out.println();

        // Deposit
        alice.deposit(10000);

        // Withdraw
        bob.withdraw(5000);

        // Transfer
        alice.transfer(bob, 8000);

        // Apply interest on savings
        System.out.println();
        alice.applyInterest();
        bob.applyInterest();

        // Print statements
        System.out.println();
        alice.printStatement();
        bob.printStatement();
        corp.printStatement();

        // List all accounts
        bank.listAllAccounts();

        // Exception handling demo
        System.out.println("========== Exception Handling Demo ==========");
        try {
            bob.withdraw(999999);
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Error: " + e.getMessage());
        }

        try {
            alice.deposit(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Error: " + e.getMessage());
        }

        System.out.println("\n========== End of Demo ==========");
    }
}
