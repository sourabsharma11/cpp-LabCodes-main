import java.util.ArrayList;
import java.util.Iterator;

class Book {
    private String isbn;
    private String title;
    private String author;
    private double price;

    public Book(String isbn, String title, String author, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "ISBN: " + isbn + " | Title: " + title + " | Author: " + author + " | Price: " + price;
    }
}

public class LibraryInventoryDemo {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book newBook) {
        for (Book b : books) {
            if (b.getIsbn().equals(newBook.getIsbn())) {
                System.out.println("Book with ISBN " + newBook.getIsbn() + " already exists.");
                return;
            }
        }
        books.add(newBook);
        System.out.println("Added: " + newBook.getTitle());
    }

    public Book searchByIsbn(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                return b;
            }
        }
        return null;
    }

    public void removeBook(String isbn) {
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book b = iterator.next();
            if (b.getIsbn().equals(isbn)) {
                iterator.remove();
                System.out.println("Removed book with ISBN " + isbn);
                return;
            }
        }
        System.out.println("Book with ISBN " + isbn + " not found.");
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in inventory.");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public static void main(String[] args) {
        LibraryInventoryDemo library = new LibraryInventoryDemo();
        library.addBook(new Book("B101", "Java Basics", "Jamal", 450.0));
        library.addBook(new Book("B102", "Data Structures", "Tawqueer", 550.0));
        library.addBook(new Book("B101", "Duplicate Java", "Dubey", 450.0));

        Book found = library.searchByIsbn("B102");
        System.out.println("Search Result: " + (found != null ? found : "Not found"));

        library.removeBook("B101");
        System.out.println("Remaining Books:");
        library.displayAllBooks();
    }
}
