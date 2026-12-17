#include <iostream>
#include <string>
using namespace std;

class BankAccount {
private:
    int accountNumber;
    string customerName;
    static int totalAccounts;

public:
    BankAccount(int acc, string name) : accountNumber(acc), customerName(name) {
        totalAccounts++;
    }

    static void displayTotalAccounts() {
        cout << "Total Bank Accounts Created: " << totalAccounts << endl;
    }
};

int BankAccount::totalAccounts = 0;

int main() {
    BankAccount b1(1001, "Alice");
    BankAccount b2(1002, "Bob");
    BankAccount b3(1003, "Charlie");
    BankAccount::displayTotalAccounts();
    return 0;
}
