package baytalhekma;

public class Book extends LibraryItem {
    private final String author;

    public Book(int id, String title, String author) {
        super(id, title);

        if (author == null || author.isBlank())
            throw new IllegalArgumentException("Invalid author");

        this.author = author.trim();
    }

    public String getType() { return "Book"; }

    public String getExtraDetail() {
        return "Author: " + author;
    }

    public double getDailyFee() {
        return 0.50;
    }
}

