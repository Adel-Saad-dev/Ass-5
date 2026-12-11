package baytalhekma;

public abstract class LibraryItem {
    private final int id;
    private final String title;
    private int borrowerId;

    public LibraryItem(int id, String title) {
        if (id <= 0 || title == null || title.isBlank())
            throw new IllegalArgumentException("Invalid ID or title");

        this.id = id;
        this.title = title.trim();
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getBorrowerId() { return borrowerId; }

    public boolean isAvailable() {
        return borrowerId == 0;
    }

    public boolean borrowBy(int memberId) {
        if (memberId <= 0 || !isAvailable()) return false;
        borrowerId = memberId;
        return true;
    }

    public boolean returnBy(int memberId) {
        if (borrowerId != memberId || memberId <= 0) return false;
        borrowerId = 0;
        return true;
    }

    public double calculateLateFee(int daysLate) {
        if (daysLate < 0)
            throw new IllegalArgumentException("Invalid days");
        return daysLate * getDailyFee();
    }

    public abstract String getType();
    public abstract String getExtraDetail();
    public abstract double getDailyFee();

    public String getSummary() {
        return getType() + " | ID: " + id + " | " + title
                + " | " + getExtraDetail() + " | "
                + (isAvailable() ? "Available" : "Borrower ID: " + borrowerId);
    }
}

