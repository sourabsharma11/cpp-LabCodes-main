#include <iostream>
#include <string>
using namespace std;

class Employee {
protected:
    int empID;
    string name;

public:
    Employee(int id = 0, string n = "") : empID(id), name(n) {}
};

class Manager : public Employee {
private:
    string department;
    double salary;

public:
    Manager(int id = 0, string n = "", string dept = "", double sal = 0.0)
        : Employee(id, n), department(dept), salary(sal) {}

    void display() {
        cout << "ID: " << empID << " | Name: " << name
             << " | Dept: " << department << " | Salary: " << salary << endl;
    }
};

int main() {
    Manager managers[5] = {
        Manager(101, "Aluu", "IT", 75000),
        Manager(102, "Bobby", "HR", 65000),
        Manager(103, "Chaman", "Finance", 80000),
        Manager(104, "Daval", "Operations", 72000),
        Manager(105, "Rohan", "Marketing", 68000)
    };

    for (int i = 0; i < 5; i++) {
        managers[i].display();
    }
    return 0;
}
