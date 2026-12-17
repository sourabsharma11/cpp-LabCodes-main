#include <iostream>
using namespace std;

class BankAccount {
public:
    int accountNumber;
    double balance;

    BankAccount(int acc, double bal) : accountNumber(acc), balance(bal) {}

    void transfer(BankAccount &receiver, double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            receiver.balance += amount;
            cout << "Transferred " << amount << " successfully." << endl;
        } else {
            cout << "Transfer failed: Insufficient balance." << endl;
        }
    }

    void display() {
        cout << "Account: " << accountNumber << " | Balance: " << balance << endl;
    }
};

int main() {
    BankAccount acc1(101, 5000.0), acc2(102, 2000.0);
    acc1.transfer(acc2, 1500.0);
    acc1.display();
    acc2.display();
    return 0;
}
