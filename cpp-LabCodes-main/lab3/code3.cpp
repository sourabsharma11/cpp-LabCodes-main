#include <iostream>
using namespace std;

class Distance {
public:
    int feet;
    int inches;

    Distance(int f = 0, int i = 0) : feet(f), inches(i) {}

    Distance addDistance(Distance d) {
        Distance total;
        total.inches = inches + d.inches;
        total.feet = feet + d.feet + (total.inches / 12);
        total.inches %= 12;
        return total;
    }

    void display() {
        cout << feet << " ft " << inches << " in" << endl;
    }
};

int main() {
    Distance d1(5, 10), d2(3, 8);
    Distance d3 = d1.addDistance(d2);
    d3.display();
    return 0;
}
