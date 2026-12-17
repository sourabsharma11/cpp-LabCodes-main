#include <iostream>
#include <fstream>
#include <cctype>
using namespace std;

int main() {
    ifstream inFile("article.txt");
    if (!inFile) {
        cout << "Error opening file." << endl;
        return 1;
    }

    char ch;
    int characters = 0, words = 0, lines = 0;
    bool inWord = false;

    while (inFile.get(ch)) {
        characters++;

        if (ch == '\n') {
            lines++;
        }

        if (isspace(ch)) {
            inWord = false;
        } else if (!inWord) {
            inWord = true;
            words++;
        }
    }

    if (characters > 0 && ch != '\n') {
        lines++;
    }

    inFile.close();

    cout << "Characters: " << characters << endl;
    cout << "Words: " << words << endl;
    cout << "Lines: " << lines << endl;

    return 0;
}
