class Book {
    final String title;
    final String author;
    final String isbn;

    Book(String title) {
        this(title, "Unknown Author");
    }

    Book(String title, String author) {
        this(title, author, "N/A");
    }

    Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + author + " [" + isbn + "]";
    }
}

class Member {
    private static final long DAILY_RATE_PAISE = 550L; // Rs. 5.50 per late day
    private static final long MS_PER_DAY = 24L * 60L * 60L * 1000L;

    final String name;

    Member(String name) {
        this.name = name;
    }

    void borrow(Book book) {
        borrow(book, 14);
    }

    void borrow(Book book, int days) {
        System.out.println(name + " borrowed " + book + " for " + days + " days [borrow(Book, int)]");
    }

    void borrow(Book... books) {
        System.out.println(name + " borrowed " + books.length + " book(s) via [borrow(Book...)]:");
        for (Book b : books) {
            System.out.println("  - " + b);
        }
    }

    long calculateFine(int days) {
        System.out.println("-> picked calculateFine(int)");
        if (days <= 0) {
            return 0L;
        }
        return days * DAILY_RATE_PAISE;
    }

    long calculateFine(long milliseconds) {
        System.out.println("-> picked calculateFine(long)");
        if (milliseconds <= 0) {
            return 0L;
        }
        // Round partial overdue days up using integer division
        long days = (milliseconds + MS_PER_DAY - 1L) / MS_PER_DAY;
        return days * DAILY_RATE_PAISE;
    }

    long calculateFine(int days, boolean isPremiumMember) {
        System.out.println("-> picked calculateFine(int, boolean)");
        if (days <= 0) {
            return 0L;
        }
        long raw = days * DAILY_RATE_PAISE;
        // Premium members get a 50% discount, rounded to nearest paisa
        return isPremiumMember ? (raw + 1L) / 2L : raw;
    }

    static String formatFine(long paise) {
        long rs = paise / 100L;
        long p = paise % 100L;
        return "Rs. " + rs + "." + (p < 10 ? "0" + p : p);
    }
}

public class Q16_LibraryFineCalculator {
    public static void main(String[] args) {
        Book b1 = new Book("Clean Code");
        Book b2 = new Book("Effective Java", "Joshua Bloch");
        Book b3 = new Book("Refactoring", "Martin Fowler", "978-0134757599");

        Member m = new Member("Ishaan");

        // Exact match: borrow(Book) beats borrow(Book...) because fixed-arity wins over varargs.
        m.borrow(b1);

        // Exact match: borrow(Book, int)
        m.borrow(b2, 7);

        // Multiple Book arguments only match varargs: borrow(Book...)
        m.borrow(b1, b2, b3);

        System.out.println();

        // Widening test: short widens to int before long, so calculateFine(int) is chosen!
        short lateShort = 4;
        long fine1 = m.calculateFine(lateShort);
        System.out.println("Fine for short(4): " + Member.formatFine(fine1));

        // byte also widens to int before long -> calculateFine(int)
        byte lateByte = 3;
        long fine2 = m.calculateFine(lateByte);
        System.out.println("Fine for byte(3):  " + Member.formatFine(fine2));

        // Explicit long literal -> calculateFine(long) (2.5 days -> rounds up to 3 days)
        long twoAndHalfDaysMs = (2L * 24 + 12) * 60 * 60 * 1000L;
        long fine3 = m.calculateFine(twoAndHalfDaysMs);
        System.out.println("Fine for 60 hrs:   " + Member.formatFine(fine3));

        // Premium member discount using integer rounding
        long fine4 = m.calculateFine(5, true);
        System.out.println("Premium 5 days:    " + Member.formatFine(fine4));
    }
}
