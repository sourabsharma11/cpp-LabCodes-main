#include <iostream>
using namespace std;

class Numbers {
private:
    int a, b;

public:
    Numbers(int x, int y) : a(x), b(y) {}

    friend void findLargest(Numbers n);
};

void findLargest(Numbers n) {
    cout << "Largest = " << ((n.a > n.b) ? n.a : n.b) << endl;
}

int main() {
    Numbers num(25, 40);
    findLargest(num);
    return 0;
}
