#include <iostream>
#include <fstream>
#include <string>
using namespace std;

int main() {
    int roll;
    string name;
    int marks;

    cout << "Enter Roll Number, Name, and Marks: ";
    cin >> roll >> name >> marks;

    ofstream outFile("students.txt", ios::app);
    if (outFile.is_open()) {
        outFile << roll << " " << name << " " << marks << endl;
        outFile.close();
        cout << "Student record saved successfully." << endl;
    } else {
        cout << "Error opening file." << endl;
    }

    return 0;
}
