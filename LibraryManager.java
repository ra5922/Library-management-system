import java.sql.*;

public class LibraryManager {
    private Connection conn;

    public LibraryManager(Connection conn) {
        this.conn = conn;
    }

    public void addBook(String title, String author) {
        String sql = "INSERT INTO books (title, author, issued) VALUES (?, ?, false)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.executeUpdate();
            System.out.println("Book added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void issueBook(int id) {
        String sql = "UPDATE books SET issued = true WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Book issued successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void returnBook(int id) {
        String sql = "UPDATE books SET issued = false WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Book returned successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewBooks() {
        String sql = "SELECT * FROM books";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- Library Books ---");
            while (rs.next()) {
                System.out.printf("ID: %d | Title: %s | Author: %s | Issued: %b%n",
                        rs.getInt("id"), rs.getString("title"), rs.getString("author"), rs.getBoolean("issued"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
