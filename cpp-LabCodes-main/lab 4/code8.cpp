#include <iostream>
using namespace std;

class B;

class A {
private:
    int valA;

public:
    A(int x) : valA(x) {}
    friend void calculateSum(A, B);
};

class B {
private:
    int valB;

public:
    B(int y) : valB(y) {}
    friend void calculateSum(A, B);
};

void calculateSum(A objA, B objB) {
    cout << "Sum = " << (objA.valA + objB.valB) << endl;
}

int main() {
    A a(10);
    B b(20);
    calculateSum(a, b);
    return 0;
}
