abstract class Account {
    String accountNumber;
    double balance;

    Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(accountNumber + " Deposited: " + amount + " | Balance: " + balance);
        }
    }

    void deposit(double amount, String description) {
        if (amount > 0) {
            balance += amount;
            System.out.println(accountNumber + " Deposited: " + amount + " (" + description + ") | Balance: " + balance);
        }
    }

    abstract void withdraw(double amount);

    double calculateInterest() {
        return 0.0;
    }
}

class SavingsAccount extends Account {
    double minBalance = 500.0;
    double interestRate = 0.04;

    SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance -= amount;
            System.out.println(accountNumber + " Withdrew: " + amount + " | Balance: " + balance);
        } else {
            System.out.println(accountNumber + " Withdrawal rejected: Minimum balance of " + minBalance + " required.");
        }
    }

    @Override
    double calculateInterest() {
        return balance * interestRate;
    }
}

class CurrentAccount extends Account {
    double overdraftLimit = 1000.0;

    CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
            System.out.println(accountNumber + " Withdrew: " + amount + " | Balance: " + balance);
        } else {
            System.out.println(accountNumber + " Withdrawal rejected: Overdraft limit exceeded.");
        }
    }
}

public class Problem05 {
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingsAccount("SAV-101", 2000.0),
            new CurrentAccount("CUR-202", 1000.0)
        };

        accounts[0].deposit(500.0, "Salary Credit");
        accounts[0].withdraw(2200.0);
        System.out.println("Savings Interest: " + accounts[0].calculateInterest());

        accounts[1].deposit(300.0);
        accounts[1].withdraw(2200.0);
        accounts[1].withdraw(500.0);
    }
}
