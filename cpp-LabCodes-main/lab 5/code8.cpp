#include <iostream>
using namespace std;

template <typename T>
class Array {
private:
    T arr[5];

public:
    void input() {
        cout << "Enter 5 elements: ";
        for (int i = 0; i < 5; i++) {
            cin >> arr[i];
        }
    }

    void display() {
        cout << "Elements: ";
        for (int i = 0; i < 5; i++) {
            cout << arr[i] << " ";
        }
        cout << endl;
    }

    T findLargest() {
        T maxVal = arr[0];
        for (int i = 1; i < 5; i++) {
            if (arr[i] > maxVal) maxVal = arr[i];
        }
        return maxVal;
    }

    T findSmallest() {
        T minVal = arr[0];
        for (int i = 1; i < 5; i++) {
            if (arr[i] < minVal) minVal = arr[i];
        }
        return minVal;
    }
};

int main() {
    Array<int> intArr;
    cout << "--- Integer Array ---" << endl;
    intArr.input();
    intArr.display();
    cout << "Largest: " << intArr.findLargest() << " | Smallest: " << intArr.findSmallest() << endl;

    Array<float> floatArr;
    cout << "\n--- Floating-Point Array ---" << endl;
    floatArr.input();
    floatArr.display();
    cout << "Largest: " << floatArr.findLargest() << " | Smallest: " << floatArr.findSmallest() << endl;

    return 0;
}
