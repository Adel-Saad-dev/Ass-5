package baytalhekma;

public class Student extends Member {
    private final int grade;

    public Student(int id, String name, int grade) {
        super(id, name);

        if (grade < 1 || grade > 12)
            throw new IllegalArgumentException("Grade must be 1-12");

        this.grade = grade;
    }

    public String getType() { return "Student"; }

    public int getBorrowingLimit() {
        return 3;
    }

    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}

