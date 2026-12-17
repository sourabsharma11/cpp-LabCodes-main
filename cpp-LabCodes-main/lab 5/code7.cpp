#include <iostream>
using namespace std;

template <typename T>
class Pair {
private:
    T first, second;

public:
    Pair(T a, T b) : first(a), second(b) {}

    T getMax() {
        return (first > second) ? first : second;
    }

    T getMin() {
        return (first < second) ? first : second;
    }

    void display() {
        cout << "Pair: (" << first << ", " << second << ")" << endl;
        cout << "Maximum: " << getMax() << " | Minimum: " << getMin() << endl;
    }
};

int main() {
    Pair<int> intPair(15, 42);
    intPair.display();

    cout << endl;

    Pair<double> doublePair(9.81, 3.14);
    doublePair.display();

    return 0;
}
