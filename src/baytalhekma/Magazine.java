package baytalhekma;


public class Magazine extends LibraryItem {
    private final int issueNumber;

    public Magazine(int id, String title, int issueNumber) {
        super(id, title);

        if (issueNumber <= 0)
            throw new IllegalArgumentException("Invalid issue number");

        this.issueNumber = issueNumber;
    }

    public String getType() { return "Magazine"; }

    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }

    public double getDailyFee() {
        return 0.25;
    }
}

