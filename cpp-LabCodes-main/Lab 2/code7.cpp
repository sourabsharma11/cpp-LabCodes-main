#include <iostream>
#include <string>
using namespace std;

class Employee {
private:
    string employeeName;
    double basicSalary;

public:
    Employee(string name, double salary) {
        employeeName = name;
        basicSalary = salary;
    }

    double calculateHRA() {
        return 0.20 * basicSalary;
    }

    double calculateDA() {
        return 0.10 * basicSalary;
    }

    void displayGrossSalary() {
        double gross = basicSalary + calculateHRA() + calculateDA();
        cout << "Employee Name: " << employeeName << endl;
        cout << "Gross Salary: " << gross << endl;
    }
};

int main() {
    Employee emp("ravi", 50000);
    emp.displayGrossSalary();
    return 0;
}
