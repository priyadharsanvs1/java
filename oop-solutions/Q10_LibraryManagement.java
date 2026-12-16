import java.util.List;

/**
 * Q10. Library Management (Hierarchical + Multilevel)
 * LibraryItem
 *  ├── Book
 *  │     └── ReferenceBook
 *  └── Magazine
 * Supports full, placeholder, and copy constructors, polymorphic late-fee
 * handling, non-borrowable ReferenceBook enforcement, and total item tracking.
 */
public class Q10_LibraryManagement {

    static abstract class LibraryItem {
        private static int totalItemsCreated = 0;

        private final String id;
        private final String title;
        private final int year;

        // Placeholder constructor
        protected LibraryItem() {
            this("TBD", "Untitled Item", 0);
        }

        // Full constructor (single counting point so constructor chaining never double-counts)
        protected LibraryItem(String id, String title, int year) {
            this.id = id;
            this.title = title;
            this.year = year;
            totalItemsCreated++;
        }

        // Copy constructor
        protected LibraryItem(LibraryItem other) {
            this(other.id + "-COPY", other.title, other.year);
        }

        public static int getTotalItemsCreated() {
            return totalItemsCreated;
        }

        public String getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public int getYear() {
            return year;
        }

        public boolean isBorrowable() {
            return true;
        }

        public abstract double calculateLateFee(int delayDays);

        public void display() {
            System.out.printf("[%s] \"%s\" (%d)", id, title, year);
        }
    }

    static class Book extends LibraryItem {
        private final String author;
        private final int pages;

        public Book() {
            super();
            this.author = "Unknown Author";
            this.pages = 0;
        }

        public Book(String id, String title, int year, String author, int pages) {
            super(id, title, year);
            this.author = author;
            this.pages = pages;
        }

        public Book(Book other) {
            super(other);
            this.author = other.author;
            this.pages = other.pages;
        }

        @Override
        public double calculateLateFee(int delayDays) {
            return Math.max(0, delayDays) * 2.0; // Rs. 2/day for books
        }

        @Override
        public void display() {
            super.display();
            System.out.printf(" | Book by %s (%d pp.)", author, pages);
        }
    }

    static class ReferenceBook extends Book {
        private final int edition;
        private final boolean isRestricted;

        public ReferenceBook() {
            super();
            this.edition = 1;
            this.isRestricted = true;
        }

        public ReferenceBook(String id, String title, int year, String author, int pages,
                             int edition, boolean isRestricted) {
            super(id, title, year, author, pages);
            this.edition = edition;
            this.isRestricted = isRestricted;
        }

        public ReferenceBook(ReferenceBook other) {
            super(other);
            this.edition = other.edition;
            this.isRestricted = other.isRestricted;
        }

        @Override
        public boolean isBorrowable() {
            return false; // Reference books cannot be borrowed
        }

        @Override
        public double calculateLateFee(int delayDays) {
            throw new UnsupportedOperationException(
                    "ReferenceBook \"" + getTitle() + "\" cannot be borrowed; late fee is not applicable.");
        }

        @Override
        public void display() {
            super.display();
            System.out.printf(" | Reference (Ed. %d, Restricted=%s)", edition, isRestricted);
        }
    }

    static class Magazine extends LibraryItem {
        private final int issueNumber;
        private final String publisher;

        public Magazine() {
            super();
            this.issueNumber = 0;
            this.publisher = "Unknown Publisher";
        }

        public Magazine(String id, String title, int year, int issueNumber, String publisher) {
            super(id, title, year);
            this.issueNumber = issueNumber;
            this.publisher = publisher;
        }

        public Magazine(Magazine other) {
            super(other);
            this.issueNumber = other.issueNumber;
            this.publisher = other.publisher;
        }

        @Override
        public double calculateLateFee(int delayDays) {
            return Math.max(0, delayDays) * 1.0; // Rs. 1/day for magazines
        }

        @Override
        public void display() {
            super.display();
            System.out.printf(" | Magazine Issue #%d (%s)", issueNumber, publisher);
        }
    }

    public static void main(String[] args) {
        Book book = new Book("B-101", "Effective Java", 2018, "Joshua Bloch", 412);
        Book bookCopy = new Book(book);
        ReferenceBook refBook = new ReferenceBook("R-201", "Oxford English Dictionary",
                2022, "Oxford Press", 2200, 3, true);
        Magazine mag = new Magazine("M-301", "ACM Queue", 2025, 42, "ACM");
        Magazine placeholderMag = new Magazine();

        List<LibraryItem> catalog = List.of(book, bookCopy, refBook, mag, placeholderMag);

        int delayDays = 5;
        System.out.println("=== Library Catalog & 5-Day Late Fee Report ===");
        for (LibraryItem item : catalog) {
            item.display();
            if (item.isBorrowable()) {
                System.out.printf(" -> %d-day Late Fee: Rs. %.2f%n",
                        delayDays, item.calculateLateFee(delayDays));
            } else {
                System.out.println(" -> In-library use only (cannot be borrowed; late fee N/A)");
            }
        }

        System.out.println("\nTotal Library Items Created (Bonus): " + LibraryItem.getTotalItemsCreated());

        assert LibraryItem.getTotalItemsCreated() == 5;
        assert Math.abs(book.calculateLateFee(5) - 10.0) < 1e-6;
        assert Math.abs(mag.calculateLateFee(5) - 5.0) < 1e-6;
        assert !refBook.isBorrowable();
    }
}
