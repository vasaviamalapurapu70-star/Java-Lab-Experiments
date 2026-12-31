package Labprograms.BookDirver;

class Book {
    // 4 instance variables
    int bookId;
    String bookName;
    String author;
    double price;

    // 1. Empty constructor
    Book() {
        bookId = 0;
        bookName = "Not Assigned";
        author = "Not Assigned";
        price = 0.0;
    }

    // 2. Constructor with 2 parameters
    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        author = "Unknown";
        price = 0.0;
    }

    // 3. Constructor with 4 parameters
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    // Display method
    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("--------------------");
    }
}


class BookDriver {
    public static void main(String[] args) {
        // Creating 4 objects

        Book b1 = new Book();

        Book b2 = new Book(101, "Java");

        Book b3 = new Book(102, "Python", "James", 450.0);

        Book b4 = new Book(103, "C Programming", "Dennis", 500.0);

        // Calling display method for all 4 objects

        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}