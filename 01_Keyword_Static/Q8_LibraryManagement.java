// Q8. Library Management System

class Book {
    private static int totalBooks = 0;

    // static block: runs once when Book is first accessed
    static {
        System.out.println("Library Book Management System is ready for operation.");
    }

    private final String isbn;
    private final String title;
    private final String author;

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    static int getTotalBooks() {
        return totalBooks;
    }

    void display() {
        System.out.println("ISBN: " + isbn + " | Title: " + title + " | Author: " + author);
    }
}

public class Q8_LibraryManagement {
    public static void main(String[] args) {
        System.out.println("Program started.");
        System.out.println("Books in collection: " + Book.getTotalBooks());  // first access -> message

        Book b1 = new Book("978-0134685991", "Effective Java", "Joshua Bloch");
        Book b2 = new Book("978-0596009205", "Head First Java", "Kathy Sierra");
        Book b3 = new Book("978-0132350884", "Clean Code", "Robert C. Martin");

        b1.display();
        b2.display();
        b3.display();
        System.out.println("Total books: " + Book.getTotalBooks());
    }
}
