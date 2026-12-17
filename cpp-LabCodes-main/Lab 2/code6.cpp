#include <iostream>
#include <string>
using namespace std;

class Text {
private:
    string str;

public:
    Text(string s) {
        str = s;
    }

    int findLength() {
        int count = 0;
        while (str[count] != '\0') {
            count++;
        }
        return count;
    }
};

int main() {
    string inputStr;
    cout << "Enter a string: ";
    getline(cin, inputStr);

    Text t(inputStr);
    cout << "Length of string = " << t.findLength() << endl;
    return 0;
}
