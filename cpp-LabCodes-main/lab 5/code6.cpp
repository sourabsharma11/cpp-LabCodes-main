#include <iostream>
using namespace std;

template <typename T>
T findLarger(T a, T b) {
    return (a > b) ? a : b;
}

template <typename T>
void swapValues(T& a, T& b) {
    T temp = a;
    a = b;
    b = temp;
}

int main() {
    int i1 = 10, i2 = 25;
    cout << "Larger int: " << findLarger(i1, i2) << endl;
    swapValues(i1, i2);
    cout << "Swapped int: " << i1 << ", " << i2 << endl;

    float f1 = 4.5f, f2 = 2.3f;
    cout << "Larger float: " << findLarger(f1, f2) << endl;
    swapValues(f1, f2);
    cout << "Swapped float: " << f1 << ", " << f2 << endl;

    double d1 = 12.75, d2 = 18.25;
    cout << "Larger double: " << findLarger(d1, d2) << endl;
    swapValues(d1, d2);
    cout << "Swapped double: " << d1 << ", " << d2 << endl;

    char c1 = 'A', c2 = 'Z';
    cout << "Larger char: " << findLarger(c1, c2) << endl;
    swapValues(c1, c2);
    cout << "Swapped char: " << c1 << ", " << c2 << endl;

    return 0;
}
