#include <iostream>
using namespace std;

class Distance {
private:
    int feet, inches;

public:
    Distance(int f = 0, int i = 0) : feet(f), inches(i) {}

    Distance operator+(const Distance& d) {
        Distance temp;
        temp.inches = inches + d.inches;
        temp.feet = feet + d.feet + (temp.inches / 12);
        temp.inches %= 12;
        return temp;
    }

    void display() {
        cout << feet << " ft " << inches << " in" << endl;
    }
};

int main() {
    Distance d1(5, 8), d2(3, 9);
    Distance d3 = d1 + d2;
    d3.display();
    return 0;
}

