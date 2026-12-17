#include <iostream>
using namespace std;

class Rectangle {
private:
    double length, breadth;

public:
    void input() {
        cout << "Enter length and breadth: ";
        cin >> length >> breadth;
    }

    double calculateArea() {
        return length * breadth;
    }

    void displayArea() {
        cout << "Area of Rectangle = " << calculateArea() << endl;
    }
};

int main() {
    Rectangle rect;
    rect.input();
    rect.displayArea();
    return 0;
}
