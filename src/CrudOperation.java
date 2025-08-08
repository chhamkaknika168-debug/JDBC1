import java.sql.*;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CrudOperation {

    // Define url, username, password
    // Create connection instance , register with driver manager
    // Prepare sql statement
    // ResultSet to hold the result
    // close connection

    private final static String URL = "jdbc:postgresql://localhost:5432/library_db";
    private final static String USERNAME = "postgres";
    private final static String PASSWORD = "Nika@120707!";

    private final static Scanner SCANNER = new Scanner(System.in);
    public static List<Book> bookList = new ArrayList<>();
//    public static void main(String[] args) throws SQLException {
//        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
//        System.out.println(conn.getSchema());
//
//    }

    public void createBook() throws SQLException{
        System.out.print("Enter book title: ");
        String title = SCANNER.nextLine();
        System.out.print("Enter book author: ");
        String author = SCANNER.nextLine();

        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        String sql = """
                insert into books(title, author)
                values( ?, ?)
                
                """;
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, title);
        ps.setString(2, author);

        int rowsAffected = ps.executeUpdate();
        if (rowsAffected > 0){
            System.out.println("Inserted Successfully");
        }
        else {
            System.out.println("Failed to insert");
        }

    }

    public void findByTitle() throws SQLException{
        System.out.print("Enter book title: ");
        String title = SCANNER.nextLine();

        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

        String sql = """
                select * from books where title ilike ?
                """;
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1,"%" + title + "%");

        ResultSet rs = ps.executeQuery();
        while (rs.next()){
            Book book = new Book(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("author")
            );
            System.out.println(book);
        }

    }

    public void updateById() throws SQLException{
        System.out.print("Enter an id to update: ");
        int id = Integer.parseInt(SCANNER.nextLine());

        if (!existsById(id)){
            System.out.print("Book not found");
            return;
        }
        System.out.print("Enter new title: ");
        String title = SCANNER.nextLine();
        System.out.print("Enter new author: ");
        String author = SCANNER.nextLine();

        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        String sql = """
                update books
                set title = ? , author = ?
                where id = ?
                """;
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, title);
        ps.setString(2, author);
        ps.setInt(3, id);

        int rowAffected = ps.executeUpdate();
        if (rowAffected > 0){
            System.out.print("Updated Successfully");
        }else {
            System.out.print("Updated failed");
        }

    }
    public void deleteById() throws SQLException {
        System.out.print("Enter book ID to delete: ");
        int id = Integer.parseInt(SCANNER.nextLine());

        if (!existsById(id)) {
            System.out.print("Book not found with ID: " + id);
            return;
        }

        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        String sql = "DELETE FROM books WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.print("Book deleted successfully!");
            } else {
                System.out.print("Failed to delete book.");
            }
        }
    }

    public void listAllBooks() throws SQLException {
        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        String sql = "SELECT * FROM books ORDER BY id";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n=== ALL BOOKS ===");

            if (!rs.isBeforeFirst()) {
                System.out.println("No books found in database.");
                return;
            }

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                ", Title: " + rs.getString("title") +
                                ", Author: " + rs.getString("author")
                );
            }
        }
    }

    private int getBookCount(Connection conn) throws SQLException {
        String sql = "SELECT COUNT(*) FROM books";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public static boolean existsById(int id) throws SQLException{
        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

        String sql = "select 1 from books where id = ? ";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        return rs.next();
    }

}
