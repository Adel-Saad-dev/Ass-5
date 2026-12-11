package baytalhekma;
public class Library {
    private final LibraryItem[] items = new LibraryItem[10];
    private final Member[] members = new Member[10];

    private int itemCount = 0;
    private int memberCount = 0;

    public boolean addItem(LibraryItem item) {
        if (itemCount == 10) {
            System.out.println("Item catalogue is full.");
            return false;
        }

        if (findItem(item.getId()) != null) {
            System.out.println("Duplicate item ID.");
            return false;
        }

        items[itemCount++] = item;
        return true;
    }

    public boolean registerMember(Member member) {
        if (memberCount == 10) {
            System.out.println("Member register is full.");
            return false;
        }

        if (findMember(member.getId()) != null) {
            System.out.println("Duplicate member ID.");
            return false;
        }

        members[memberCount++] = member;
        return true;
    }

    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++)
            if (items[i].getId() == id)
                return items[i];

        return null;
    }

    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++)
            if (members[i].getId() == id)
                return members[i];

        return null;
    }

    public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Member ID not found.");
            return false;
        }

        if (item == null) {
            System.out.println("Item ID not found.");
            return false;
        }

        if (!item.isAvailable()) {
            System.out.println("Item is already borrowed.");
            return false;
        }

        if (!member.canBorrow()) {
            System.out.println("Borrowing limit reached.");
            return false;
        }

        if (item.borrowBy(memberId)) {
            member.addBorrowed();
            return true;
        }

        return false;
    }

    public double returnItem(int memberId, int itemId, int daysLate) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (daysLate < 0) {
            System.out.println("Late days cannot be negative.");
            return -1;
        }

        if (member == null || item == null) {
            System.out.println("Member or item not found.");
            return -1;
        }

        if (item.getBorrowerId() != memberId) {
            System.out.println("This member does not hold this item.");
            return -1;
        }

        double fee = item.calculateLateFee(daysLate);

        if (item.returnBy(memberId)) {
            member.removeBorrowed();
            return fee;
        }

        return -1;
    }

    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items registered.");
            return;
        }

        for (int i = 0; i < itemCount; i++)
            System.out.println(items[i].getSummary());
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members registered.");
            return;
        }

        for (int i = 0; i < memberCount; i++)
            System.out.println(members[i].getSummary());
    }
}
