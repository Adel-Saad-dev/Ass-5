package baytalhekma;
import java.util.Scanner;
public class Main {
    static Scanner input = new Scanner(System.in);
    static Library library = new Library();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== BAYT AL HEKMA LIBRARY =====");
            System.out.println("1. Add Item");
            System.out.println("2. Register Member");
            System.out.println("3. Display Items");
            System.out.println("4. Display Members");
            System.out.println("5. Borrow Item");
            System.out.println("6. Return Item");
            System.out.println("0. Exit");

            choice = readInt("Choose: ");

            switch (choice) {
                case 1 -> addItem();
                case 2 -> addMember();
                case 3 -> library.displayItems();
                case 4 -> library.displayMembers();
                case 5 -> borrowItem();
                case 6 -> returnItem();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    static void addItem() {
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");

        int type = readInt("Choose type: ");
        int id = readInt("ID: ");
        String title = readText("Title: ");

        try {
            LibraryItem item;

            switch (type) {
                case 1:
                    item = new Book(id, title, readText("Author: "));
                    break;

                case 2:
                    item = new Magazine(id, title, readInt("Issue number: "));
                    break;

                case 3:
                    item = new DVD(id, title, readInt("Duration: "));
                    break;

                default:
                    System.out.println("Invalid type.");
                    return;
            }

            if (library.addItem(item))
                System.out.println("Item added successfully.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void addMember() {
        System.out.println("1. Student");
        System.out.println("2. Teacher");

        int type = readInt("Choose type: ");
        int id = readInt("ID: ");
        String name = readText("Name: ");

        try {
            Member member;

            switch (type) {
                case 1:
                    member = new Student(id, name, readInt("Grade: "));
                    break;

                case 2:
                    member = new Teacher(id, name, readText("Department: "));
                    break;

                default:
                    System.out.println("Invalid type.");
                    return;
            }

            if (library.registerMember(member))
                System.out.println("Member registered successfully.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void borrowItem() {
        int memberId = readInt("Member ID: ");
        int itemId = readInt("Item ID: ");

        if (library.borrowItem(memberId, itemId))
            System.out.println("Borrow successful.");
    }

    static void returnItem() {
        int memberId = readInt("Member ID: ");
        int itemId = readInt("Item ID: ");
        int days = readInt("Late days: ");

        double fee = library.returnItem(memberId, itemId, days);

        if (fee >= 0)
            System.out.printf("Return successful. Fee: EGP %.2f%n", fee);
    }

    static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static String readText(String message) {
        while (true) {
            System.out.print(message);

            String text = input.nextLine().trim();

            if (!text.isEmpty())
                return text;

            System.out.println("This field cannot be empty.");
        }
    }
}
