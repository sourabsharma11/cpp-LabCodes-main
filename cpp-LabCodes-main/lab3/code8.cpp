#include <iostream>
#include <string>
using namespace std;

class Book {
public:
    int bookID;
    string title;
    int copies;

    Book(int id = 0, string t = "", int c = 0) : bookID(id), title(t), copies(c) {}

    void exchange(Book &other) {
        swap(bookID, other.bookID);
        swap(title, other.title);
        swap(copies, other.copies);
    }

    void display() {
        cout << "ID: " << bookID << " | Title: " << title << " | Copies: " << copies << endl;
    }
};

Book getMoreCopies(Book b1, Book b2) {
    return (b1.copies >= b2.copies) ? b1 : b2;
}

int main() {
    Book b1(101, "C++ Primer", 12), b2(102, "Clean Code", 20);

    Book popular = getMoreCopies(b1, b2);
    cout << "Book with more copies -> ";
    popular.display();

    b1.exchange(b2);
    cout << "\nAfter Exchange:" << endl;
    b1.display();
    b2.display();

    return 0;
}
