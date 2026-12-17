#include <iostream>
#include <string>
using namespace std;

class Student {
private:
    string name;
    int rollNo;
    int marks[5];

public:
    Student() {
        cout << "Enter Student Name: ";
        getline(cin, name);
        cout << "Enter Roll Number: ";
        cin >> rollNo;
        cout << "Enter marks for 5 subjects: ";
        for (int i = 0; i < 5; i++) {
            cin >> marks[i];
        }
    }

    int calculateTotal() {
        int total = 0;
        for (int i = 0; i < 5; i++) {
            total += marks[i];
        }
        return total;
    }

    double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    char determineGrade() {
        double p = calculatePercentage();
        if (p >= 90) return 'A';
        else if (p >= 75) return 'B';
        else if (p >= 60) return 'C';
        else if (p >= 40) return 'D';
        else return 'F';
    }

    void displayResult() {
        cout << "\n--- Student Result ---" << endl;
        cout << "Name: " << name << endl;
        cout << "Roll No: " << rollNo << endl;
        cout << "Total Marks: " << calculateTotal() << " / 500" << endl;
        cout << "Percentage: " << calculatePercentage() << "%" << endl;
        cout << "Grade: " << determineGrade() << endl;
    }
};

int main() {
    Student s;
    s.displayResult();
    return 0;
}
