#include <iostream>
using namespace std;

class UnderAgeException {};

int main() {
    int age;
    cin >> age;

    try {
        if (age < 18) {
            throw UnderAgeException();
        }
        cout << "Eligible for voting." << endl;
    } catch (UnderAgeException) {
        cout << "Exception: Not eligible for voting." << endl;
    }

    return 0;
}
