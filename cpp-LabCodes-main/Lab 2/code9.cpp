#include <iostream>
#include <string>
using namespace std;

class BankAccount {
private:
    string accountNumber;
    double balance;

public:
    BankAccount(string accNum, double initialBalance) {
        accountNumber = accNum;
        balance = initialBalance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            cout << "Deposited: " << amount << endl;
        }
    }

    void withdraw(double amount) {
        if (amount <= balance && amount > 0) {
            balance -= amount;
            cout << "Withdrawn: " << amount << endl;
        } else {
            cout << "Insufficient balance or invalid amount!" << endl;
        }
    }

    void displayBalance() {
        cout << "Account: " << accountNumber << " | Current Balance: " << balance << endl;
    }
};

int main() {
    BankAccount acc("ACC1001", 1000.0);
    acc.displayBalance();
    acc.deposit(500.0);
    acc.withdraw(300.0);
    acc.withdraw(1500.0);
    acc.displayBalance();
    return 0;
}
