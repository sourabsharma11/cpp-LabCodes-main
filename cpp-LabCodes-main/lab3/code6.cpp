#include <iostream>
#include <string>
using namespace std;

class Employee {
public:
    string name;
    double salary;

    Employee(string n = "", double s = 0.0) : name(n), salary(s) {}

    void display() {
        cout << "Name: " << name << ", Salary: " << salary << endl;
    }
};

Employee getHighestSalary(Employee emp[], int size) {
    Employee highest = emp[0];
    for (int i = 1; i < size; i++) {
        if (emp[i].salary > highest.salary) {
            highest = emp[i];
        }
    }
    return highest;
}

Employee applyIncrement(Employee e) {
    e.salary += e.salary * 0.10;
    return e;
}

int main() {
    Employee staff[3] = {
        Employee("Ravi", 50000),
        Employee("Lalit", 65000),
        Employee("Dhruv", 58000)
    };

    Employee topEarner = getHighestSalary(staff, 3);
    cout << "Highest Salary -> ";
    topEarner.display();

    Employee revised = applyIncrement(topEarner);
    cout << "After 10% Increment -> ";
    revised.display();

    return 0;
}
