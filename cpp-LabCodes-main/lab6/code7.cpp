#include <iostream>
using namespace std;

int main() {
    double num1, num2;
    char op;
    cin >> num1 >> op >> num2;

    try {
        if (op != '+' && op != '-' && op != '*' && op != '/') {
            throw op;
        }
        if (op == '/' && num2 == 0) {
            throw 0;
        }

        switch (op) {
            case '+': cout << num1 + num2 << endl; break;
            case '-': cout << num1 - num2 << endl; break;
            case '*': cout << num1 * num2 << endl; break;
            case '/': cout << num1 / num2 << endl; break;
        }
    } catch (int) {
        cout << "Division by Zero Error." << endl;
    } catch (char) {
        cout << "Invalid Operator Error." << endl;
    }

    return 0;
}
