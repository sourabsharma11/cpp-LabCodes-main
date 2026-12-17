#include <iostream>
using namespace std;

class Marks {
private:
    int marks[5];

public:
    Marks() {
        cout << "Enter marks of 5 students: ";
        for (int i = 0; i < 5; i++) {
            cin >> marks[i];
        }
    }

    int findHighest() {
        int maxMark = marks[0];
        for (int i = 1; i < 5; i++) {
            if (marks[i] > maxMark) {
                maxMark = marks[i];
            }
        }
        return maxMark;
    }

    void displayResult() {
        cout << "Highest Mark = " << findHighest() << endl;
    }
};

int main() {
    Marks m;
    m.displayResult();
    return 0;
}
