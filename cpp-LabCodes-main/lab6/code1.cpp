#include <iostream>
using namespace std;

int main() {
    int num, den;
    cin >> num >> den;

    try {
        if (den == 0) {
            throw "Error: Division by zero is not allowed.";
        }
        cout << "Result: " << (double)num / den << endl;
    } catch (const char* msg) {
        cout << msg << endl;
    }

    return 0;
}
