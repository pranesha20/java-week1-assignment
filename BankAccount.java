public class BankAccount {

    private double balance;

    public BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Enter a valid deposit amount.");
        }

        balance += amount;
        System.out.println("Amount deposited successfully.");
    }

    public void withdraw(double amount) {
        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Enter a valid withdrawal amount.");
        }

        if (amount > balance) {
            throw new IllegalStateException("Insufficient balance.");
        }

        balance -= amount;
        System.out.println("Amount withdrawn successfully.");
    }

    public double getBalance() {
        return balance;
    }
}