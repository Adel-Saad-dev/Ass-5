package baytalhekma;
public class DVD extends LibraryItem {
    private final int duration;

    public DVD(int id, String title, int duration) {
        super(id, title);

        if (duration <= 0)
            throw new IllegalArgumentException("Invalid duration");

        this.duration = duration;
    }

    public String getType() { return "DVD"; }

    public String getExtraDetail() {
        return "Duration: " + duration + " minutes";
    }

    public double getDailyFee() {
        return 1.00;
    }
}

