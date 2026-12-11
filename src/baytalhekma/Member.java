package baytalhekma;

public abstract class Member {
    private final int id;
    private final String name;
    private int borrowedCount;

    public Member(int id, String name) {
        if (id <= 0 || name == null || name.isBlank())
            throw new IllegalArgumentException("Invalid ID or name");

        this.id = id;
        this.name = name.trim();
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public abstract String getType();
    public abstract int getBorrowingLimit();
    public abstract String getExtraDetail();

    public boolean canBorrow() {
        return borrowedCount < getBorrowingLimit();
    }

    public void addBorrowed() {
        borrowedCount++;
    }

    public void removeBorrowed() {
        if (borrowedCount > 0)
            borrowedCount--;
    }

    public String getSummary() {
        return getType() + " | ID: " + id + " | " + name
                + " | " + getExtraDetail()
                + " | Held: " + borrowedCount + "/" + getBorrowingLimit();
    }
}

