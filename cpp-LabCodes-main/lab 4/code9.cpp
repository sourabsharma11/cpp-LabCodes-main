#include <iostream>
using namespace std;

class Interest {
public:
    inline double calculateSI(double P, double R, double T) {
        return (P * R * T) / 100.0;
    }
};

int main() {
    Interest obj;
    cout << "SI = " << obj.calculateSI(10000, 5, 2) << endl;
    return 0;
}
