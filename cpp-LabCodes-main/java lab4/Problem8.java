class BankAccount {
    String accountNumber;
    double balance;

    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void withdraw(double amount) {
        try {
            if (amount <= 0) {
                throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
            }
            if (amount > balance) {
                throw new Exception("Insufficient balance.");
            }
            balance -= amount;
            System.out.println("Withdrawal successful. Remaining balance: " + balance);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction attempt completed for account " + accountNumber);
        }
    }
}

public class Problem8 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC-901", 5000.0);
        account.withdraw(-100.0);
        account.withdraw(6000.0);
        account.withdraw(1500.0);
    }
}
