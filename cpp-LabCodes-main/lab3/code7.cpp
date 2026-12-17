#include <iostream>
using namespace std;

class Rectangle {
public:
    double length, width;

    Rectangle(double l = 0, double w = 0) : length(l), width(w) {}

    double area() {
        return length * width;
    }

    bool hasEqualArea(Rectangle r) {
        return area() == r.area();
    }

    void display() {
        cout << "Length: " << length << ", Width: " << width << endl;
    }
};

Rectangle mergeRectangles(Rectangle r1, Rectangle r2) {
    return Rectangle(r1.length + r2.length, r1.width + r2.width);
}

int main() {
    Rectangle r1(4, 6), r2(3, 8);

    if (r1.hasEqualArea(r2))
        cout << "Both rectangles have equal area." << endl;
    else
        cout << "Areas are different." << endl;

    Rectangle merged = mergeRectangles(r1, r2);
    cout << "Merged Rectangle -> ";
    merged.display();

    return 0;
}
