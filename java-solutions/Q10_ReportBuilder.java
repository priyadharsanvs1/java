// Approach (a): Telescoping constructors with this(...) chaining
class TelescopingReport {
    final String title;
    final String author;
    final int pages;
    final String format;
    final String colour;

    TelescopingReport(String title) {
        this(title, "Anonymous");
    }

    TelescopingReport(String title, String author) {
        this(title, author, 10);
    }

    TelescopingReport(String title, String author, int pages) {
        this(title, author, pages, "PDF");
    }

    TelescopingReport(String title, String author, int pages, String format) {
        this(title, author, pages, format, "Monochrome");
    }

    TelescopingReport(String title, String author, int pages, String format, String colour) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    @Override
    public String toString() {
        return "TelescopingReport[" + title + ", " + author + ", " + pages + "p, " + format + ", " + colour + "]";
    }
}

// Approaches (b) and (c) on Report
class Report {
    private final String title;
    private final String author;
    private final int pages;
    private final String format;
    private final String colour;

    private Report(String title, String author, int pages, String format, String colour) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    // Approach (b): Static factory methods
    static Report quick(String title) {
        return new Report(title, "Anonymous", 5, "PDF", "Monochrome");
    }

    static Report full(String title, String author, int pages) {
        return new Report(title, author, pages, "PDF", "Full Colour");
    }

    // Approach (c): Nested Builder
    static class Builder {
        private final String title;
        private String author = "Anonymous";
        private int pages = 10;
        private String format = "PDF";
        private String colour = "Monochrome";

        Builder(String title) {
            this.title = title;
        }

        Builder author(String author) {
            this.author = author;
            return this;
        }

        Builder pages(int pages) {
            this.pages = pages;
            return this;
        }

        Builder format(String format) {
            this.format = format;
            return this;
        }

        Builder colour(String colour) {
            this.colour = colour;
            return this;
        }

        Report build() {
            return new Report(title, author, pages, format, colour);
        }
    }

    @Override
    public String toString() {
        return "Report[" + title + ", " + author + ", " + pages + "p, " + format + ", " + colour + "]";
    }
}

/*
 * Comparison:
 * When a class has many optional fields, I would choose the Builder pattern (approach c).
 * Telescoping constructors quickly become hard to read and easy to mix up when multiple
 * parameters share the same type (like format and colour). Static factories work nicely
 * for a couple of common presets (like quick/full), but they don't let callers pick arbitrary
 * combinations of optional fields. Builder keeps construction readable, lets you set only
 * what you need in any order, and still keeps the final Report object immutable.
 */
public class Q10_ReportBuilder {
    public static void main(String[] args) {
        TelescopingReport r1 = new TelescopingReport("Q4 Sales", "Priya", 24, "PDF", "Full Colour");
        Report r2 = Report.full("Q4 Sales", "Priya", 24);
        Report r3 = new Report.Builder("Q4 Sales")
                .author("Priya")
                .pages(24)
                .format("PDF")
                .colour("Full Colour")
                .build();

        Report quickSample = Report.quick("Daily Summary");

        System.out.println("Telescoping: " + r1);
        System.out.println("Factory:     " + r2);
        System.out.println("Builder:     " + r3);
        System.out.println("Quick:       " + quickSample);
    }
}
