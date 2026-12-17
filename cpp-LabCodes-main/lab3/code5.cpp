#include <iostream>
#include <cmath>
using namespace std;

class Complex {
public:
    float real, imag;

    Complex(float r = 0, float i = 0) : real(r), imag(i) {}
    Complex add(Complex c) {
        return Complex(real + c.real, imag + c.imag);
    }

    
    Complex multiply(Complex c) {
        return Complex((real * c.real) - (imag * c.imag),
                       (real * c.imag) + (imag * c.real));
    }

    void display() {
        cout << real << (imag >= 0 ? " + " : " - ") << std::fabs(imag) << "i" << endl;
    }
};


Complex subtract(Complex c1, Complex c2) {
    return Complex(c1.real - c2.real, c1.imag - c2.imag);
}

int main() {
    Complex c1(4, 3), c2(2, 1);
    
    Complex sum = c1.add(c2);
    Complex diff = subtract(c1, c2);
    Complex prod = c1.multiply(c2);

    cout << "Addition: "; sum.display();
    cout << "Subtraction: "; diff.display();
    cout << "Multiplication: "; prod.display();
    return 0;
}
