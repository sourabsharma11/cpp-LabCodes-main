#include <iostream>
using namespace std;

class BankAccount {
private:
    double balance;

public:
    BankAccount(double b) {
        balance = b;
    }

    void withdraw(double amount) {
        if (amount > balance) {
            throw "Error: Insufficient Balance.";
        }
        balance -= amount;
        cout << "Withdrawal successful. Remaining Balance: " << balance << endl;
    }
};

int main() {
    double bal, amt;
    cout << "Balance: ";
    cin >> bal;
    cout << "Withdraw: ";
    cin >> amt;

    BankAccount acc(bal);

    try {
        acc.withdraw(amt);
    } catch (const char* msg) {
        cout << msg << endl;
    }

    return 0;
}
