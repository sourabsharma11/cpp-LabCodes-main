#include <iostream>
using namespace std;

class Result {
public:
    int rollNumber;
    int marks[5];

    Result(int r = 0, int m[] = nullptr) : rollNumber(r) {
        for (int i = 0; i < 5; i++) {
            marks[i] = (m != nullptr) ? m[i] : 0;
        }
    }

    int getTotal() {
        int sum = 0;
        for (int i = 0; i < 5; i++) sum += marks[i];
        return sum;
    }

    // 1. Compare total marks with another Result object
    void compareTotal(Result other) {
        int t1 = getTotal(), t2 = other.getTotal();
        if (t1 > t2)
            cout << "Roll " << rollNumber << " scored higher than Roll " << other.rollNumber << endl;
        else if (t2 > t1)
            cout << "Roll " << other.rollNumber << " scored higher than Roll " << rollNumber << endl;
        else
            cout << "Both Roll " << rollNumber << " and Roll " << other.rollNumber << " have equal total marks." << endl;
    }

    void display() {
        cout << "Roll No: " << rollNumber << " | Total Marks: " << getTotal() << " | Marks: ";
        for (int i = 0; i < 5; i++) cout << marks[i] << " ";
        cout << endl;
    }
};

// 2. Non-member function returning topper among three Result objects
Result findTopper(Result r1, Result r2, Result r3) {
    Result top = r1;
    if (r2.getTotal() > top.getTotal()) top = r2;
    if (r3.getTotal() > top.getTotal()) top = r3;
    return top;
}

// 3. Apply grace marks (max 5 per subject, total grace <= 20, max subject score 100)
Result applyGraceMarks(Result r) {
    int totalGrace = 0;
    for (int i = 0; i < 5; i++) {
        int grace = 5;
        if (r.marks[i] + grace > 100) {
            grace = 100 - r.marks[i];
        }
        if (totalGrace + grace > 20) {
            grace = 20 - totalGrace;
        }
        r.marks[i] += grace;
        totalGrace += grace;
    }
    return r;
}

int main() {
    int m1[5] = {78, 82, 91, 85, 88};
    int m2[5] = {90, 92, 89, 94, 91};
    int m3[5] = {65, 70, 72, 68, 74};

    Result r1(1, m1), r2(2, m2), r3(3, m3);

    r1.compareTotal(r2);

    Result topper = findTopper(r1, r2, r3);
    cout << "Topper -> ";
    topper.display();

    Result graced = applyGraceMarks(r3);
    cout << "After Grace Marks -> ";
    graced.display();

    return 0;
}
