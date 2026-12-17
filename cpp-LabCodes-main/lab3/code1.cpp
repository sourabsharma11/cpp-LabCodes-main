#include <iostream>
using namespace std;

class Number {
public:
    int val;
    void accept() {
        cout << "Enter a number: ";
        cin >> val;
    }
    void display() {
        cout << "Sum: " << val << endl;
    }
};

Number add(Number n1, Number n2) {
    Number res;
    res.val = n1.val + n2.val;
    return res;
}

int main() {
    Number n1, n2, sum;
    n1.accept();
    n2.accept();
    sum = add(n1, n2);
    sum.display();
    return 0;
}
