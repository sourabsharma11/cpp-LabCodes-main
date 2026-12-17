#include <iostream>
#include <string>
using namespace std;

class Book {
private:
    int bookID;
    string bookName;
    double price;
    static int totalBooks;

public:
    Book(int id, string name, double p) : bookID(id), bookName(name), price(p) {
        totalBooks++;
    }

    inline double getDiscountedPrice() {
        return price - (price * 0.10);
    }

    bool operator>(const Book& b) {
        return price > b.price;
    }

    double getPrice() {
        return price;
    }

    static int getTotalBooks() {
        return totalBooks;
    }

    friend void displayCostlier(Book b1, Book b2);
};

int Book::totalBooks = 0;

void displayCostlier(Book b1, Book b2) {
    Book costlier = (b1 > b2) ? b1 : b2;
    cout << "\nCostlier Book:" << endl;
    cout << "ID: " << costlier.bookID << endl;
    cout << "Name: " << costlier.bookName << endl;
    cout << "Price: " << costlier.price << endl;
    cout << "\nTotal Books = " << Book::getTotalBooks() << endl;
    cout << "Discounted Price = " << costlier.getDiscountedPrice() << endl;
}

int main() {
    Book b1(101, "Data Structures", 500);
    Book b2(102, "C++ Programming", 700);

    cout << "Book 1 Price = " << b1.getPrice() << endl;
    cout << "Book 2 Price = " << b2.getPrice() << endl;

    displayCostlier(b1, b2);
    return 0;
}
