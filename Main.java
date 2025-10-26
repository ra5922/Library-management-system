import java.sql.Connection;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            System.out.println("Cannot continue without database connection.");
            return;
        }

        LibraryManager manager = new LibraryManager(conn);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. View All Books");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    manager.addBook(title, author);
                }
                case 2 -> {
                    System.out.print("Enter book ID to issue: ");
                    int id = sc.nextInt();
                    manager.issueBook(id);
                }
                case 3 -> {
                    System.out.print("Enter book ID to return: ");
                    int id = sc.nextInt();
                    manager.returnBook(id);
                }
                case 4 -> manager.viewBooks();
                case 5 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
