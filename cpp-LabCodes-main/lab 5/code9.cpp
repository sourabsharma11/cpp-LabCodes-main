#include <iostream>
using namespace std;

template <typename T>
class Result {
private:
    T marks[5];

public:
    Result(T m1, T m2, T m3, T m4, T m5) {
        marks[0] = m1;
        marks[1] = m2;
        marks[2] = m3;
        marks[3] = m4;
        marks[4] = m5;
    }

    T getTotal() {
        T sum = 0;
        for (int i = 0; i < 5; i++) sum += marks[i];
        return sum;
    }

    double getAverage() {
        return static_cast<double>(getTotal()) / 5.0;
    }

    T getHighest() {
        T high = marks[0];
        for (int i = 1; i < 5; i++) {
            if (marks[i] > high) high = marks[i];
        }
        return high;
    }

    T getLowest() {
        T low = marks[0];
        for (int i = 1; i < 5; i++) {
            if (marks[i] < low) low = marks[i];
        }
        return low;
    }

    void display() {
        cout << "Marks: ";
        for (int i = 0; i < 5; i++) cout << marks[i] << " ";
        cout << "\nTotal: " << getTotal()
             << "\nAverage: " << getAverage()
             << "\nHighest: " << getHighest()
             << "\nLowest: " << getLowest() << endl;
    }
};

int main() {
    cout << "--- Integer Marks Result ---" << endl;
    Result<int> r1(85, 92, 78, 88, 95);
    r1.display();

    cout << "\n--- Floating-Point Marks Result ---" << endl;
    Result<float> r2(84.5f, 91.0f, 76.5f, 89.25f, 94.75f);
    r2.display();

    return 0;
}
