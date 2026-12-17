#include <iostream>
#include <string>
using namespace std;

class Book {
protected:
    string title;
    string author;

public:
    Book(string t = "", string a = "") : title(t), author(a) {}
};

class EBook : public Book {
private:
    double fileSize;
    string fileFormat;

public:
    EBook(string t = "", string a = "", double size = 0.0, string fmt = "")
        : Book(t, a), fileSize(size), fileFormat(fmt) {}

    void display() {
        cout << "Title: " << title << " | Author: " << author
             << " | Size: " << fileSize << " MB | Format: " << fileFormat << endl;
    }
};

int main() {
    EBook ebooks[3] = {
        EBook("Clean Code", "Robert C. Martin", 4.5, "PDF"),
        EBook("The Pragmatic Programmer", "Andrew Hunt", 3.2, "EPUB"),
        EBook("Design Patterns", "Erich Gamma", 6.8, "MOBI")
    };

    for (int i = 0; i < 3; i++) {
        ebooks[i].display();
    }
    return 0;
}
