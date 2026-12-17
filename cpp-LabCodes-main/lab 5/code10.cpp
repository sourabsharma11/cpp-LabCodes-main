#include <iostream>
#include <string>
using namespace std;

class Person {
protected:
    string name;
    int age;

public:
    Person(string n = "", int a = 0) : name(n), age(a) {}
};

class Teacher : public Person {
private:
    string subject;
    double salary;

public:
    Teacher(string n = "", int a = 0, string sub = "", double sal = 0.0)
        : Person(n, a), subject(sub), salary(sal) {}

    void display() {
        cout << "Teacher -> Name: " << name << " | Age: " << age
             << " | Subject: " << subject << " | Salary: " << salary << endl;
    }
};

class ResearchScholar : public Person {
private:
    string researchTopic;
    string supervisor;

public:
    ResearchScholar(string n = "", int a = 0, string topic = "", string sup = "")
        : Person(n, a), researchTopic(topic), supervisor(sup) {}

    void display() {
        cout << "Research Scholar -> Name: " << name << " | Age: " << age
             << " | Topic: " << researchTopic << " | Supervisor: " << supervisor << endl;
    }
};

template <typename T>
class RecordManager {
private:
    T records[10];
    int count;

public:
    RecordManager() : count(0) {}

    void addRecord(T rec) {
        if (count < 10) {
            records[count++] = rec;
        }
    }

    void displayAll() {
        for (int i = 0; i < count; i++) {
            records[i].display();
        }
    }
};

int main() {
    RecordManager<Teacher> teacherMgr;
    teacherMgr.addRecord(Teacher("Dr. Sharma", 45, "OOP in C++", 95000));
    teacherMgr.addRecord(Teacher("Prof. Verma", 38, "Data Structures", 82000));

    RecordManager<ResearchScholar> scholarMgr;
    scholarMgr.addRecord(ResearchScholar("Rohan", 26, "Machine Learning", "Dr. Sharma"));
    scholarMgr.addRecord(ResearchScholar("Priya", 25, "Cloud Security", "Prof. Verma"));

    cout << "--- Teacher Records ---" << endl;
    teacherMgr.displayAll();

    cout << "\n--- Research Scholar Records ---" << endl;
    scholarMgr.displayAll();

    return 0;
}
