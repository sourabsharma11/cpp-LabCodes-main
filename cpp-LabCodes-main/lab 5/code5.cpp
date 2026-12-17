#include <iostream>
using namespace std;

class Account {
protected:
    int accountNumber;
    double balance;

public:
    Account(int acc, double bal) : accountNumber(acc), balance(bal) {}

    virtual void display() {
        cout << "Account No: " << accountNumber << " | Balance: " << balance << endl;
    }
};

class SavingsAccount : public Account {
private:
    double interestRate;

public:
    SavingsAccount(int acc, double bal, double rate)
        : Account(acc, bal), interestRate(rate) {}

    void display() override {
        cout << "[Savings Account] No: " << accountNumber
             << " | Balance: " << balance
             << " | Interest Rate: " << interestRate << "%" << endl;
    }
};

class CurrentAccount : public Account {
private:
    double overdraftLimit;

public:
    CurrentAccount(int acc, double bal, double limit)
        : Account(acc, bal), overdraftLimit(limit) {}

    void display() override {
        cout << "[Current Account] No: " << accountNumber
             << " | Balance: " << balance
             << " | Overdraft Limit: " << overdraftLimit << endl;
    }
};

int main() {
    SavingsAccount s1(1001, 15000.0, 4.5);
    CurrentAccount c1(2001, 50000.0, 20000.0);

    Account* ptr1 = &s1;
    Account* ptr2 = &c1;

    ptr1->display();
    ptr2->display();
    return 0;
}
