#include <iostream>
using namespace std;

class Student {
public:
    int rollNo;
    float marks;

    void input() {
        cout << "Enter Roll No and Marks: ";
        cin >> rollNo >> marks;
    }

    void display() {
        cout << "Top Student -> Roll No: " << rollNo << ", Marks: " << marks << endl;
    }
};

Student findTop(Student s1, Student s2) {
    return (s1.marks >= s2.marks) ? s1 : s2;
}

int main() {
    Student s1, s2, top;
    s1.input();
    s2.input();
    top = findTop(s1, s2);
    top.display();
    return 0;
}
