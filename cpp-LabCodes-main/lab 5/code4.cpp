#include <iostream>
#include <string>
using namespace std;

class Vehicle {
protected:
    string regNumber;
    string company;

public:
    Vehicle(string reg, string comp) : regNumber(reg), company(comp) {}
};

class Car : public Vehicle {
private:
    string fuelType;
    int engineCapacity;

public:
    Car(string reg, string comp, string fuel, int cc)
        : Vehicle(reg, comp), fuelType(fuel), engineCapacity(cc) {}

    void display() {
        cout << "Car -> Reg: " << regNumber << " | Company: " << company
             << " | Fuel: " << fuelType << " | Engine: " << engineCapacity << "cc" << endl;
    }
};

class Bike : public Vehicle {
private:
    string fuelType;
    int engineCapacity;

public:
    Bike(string reg, string comp, string fuel, int cc)
        : Vehicle(reg, comp), fuelType(fuel), engineCapacity(cc) {}

    void display() {
        cout << "Bike -> Reg: " << regNumber << " | Company: " << company
             << " | Fuel: " << fuelType << " | Engine: " << engineCapacity << "cc" << endl;
    }
};

int main() {
    Car c1("JK02AB1234", "Hyundai", "Petrol", 1197);
    Car c2("JK02CD5678", "Tata", "Diesel", 1497);
    Bike b1("JK02XY9876", "Royal Enfield", "Petrol", 349);

    c1.display();
    c2.display();
    b1.display();
    return 0;
}
