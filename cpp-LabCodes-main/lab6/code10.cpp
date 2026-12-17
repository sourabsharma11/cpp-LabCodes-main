#include <iostream>
#include <fstream>
using namespace std;

int main() {
    ifstream source("source.txt");
    ofstream dest("destination.txt");

    if (!source || !dest) {
        cout << "Error opening files." << endl;
        return 1;
    }

    char ch;
    while (source.get(ch)) {
        dest.put(ch);
    }

    source.close();
    dest.close();

    cout << "File copied successfully." << endl;

    return 0;
}
