#include <iostream>
#include <string>
using namespace std;

class Product {
public:
    string name;
    double price;
    int quantity;

    Product(string n = "", double p = 0.0, int q = 0) : name(n), price(p), quantity(q) {}

    double totalValue() {
        return price * quantity;
    }

    Product combineInventory(Product p) {
        return Product(name + " & " + p.name, price + p.price, quantity + p.quantity);
    }

    void display() {
        cout << "Product: " << name << " | Price: " << price << " | Qty: " << quantity << endl;
    }
};

Product getHigherValueProduct(Product p1, Product p2) {
    return (p1.totalValue() >= p2.totalValue()) ? p1 : p2;
}

int main() {
    Product p1("Laptop", 50000, 2), p2("Phone", 30000, 4);

    Product higher = getHigherValueProduct(p1, p2);
    cout << "Higher Total Value -> ";
    higher.display();

    Product combined = p1.combineInventory(p2);
    cout << "Combined Inventory -> ";
    combined.display();

    return 0;
}
