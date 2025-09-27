package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BorrowTransactionDAO {
    public static void listBorrowedBooks(int studentId) {
    String query = "SELECT bt.id AS transaction_id, b.title, b.author, bt.borrow_date " +
                   "FROM BorrowTransaction bt " +
                   "JOIN Book b ON bt.book_id = b.id " +
                   "WHERE bt.student_id = ? AND bt.status = 'borrowed'";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query)) {

        stmt.setInt(1, studentId);
        ResultSet rs = stmt.executeQuery();

        System.out.println("Transaction ID | Book Title           | Author           | Borrow Date");
        System.out.println("--------------------------------------------------------------------");

        boolean hasRecords = false;
        while (rs.next()) {
            hasRecords = true;
            int transactionId = rs.getInt("transaction_id");
            String title = rs.getString("title");
            String author = rs.getString("author");
            String borrowDate = rs.getString("borrow_date");

            System.out.printf("%12d | %-20s | %-15s | %s\n", transactionId, title, author, borrowDate);
        }

        if (!hasRecords) {
            System.out.println("No borrowed books found.");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public static boolean returnBook(int transactionId) {
    String selectQuery = "SELECT book_id FROM BorrowTransaction WHERE id = ? AND status = 'borrowed'";
    String updateBorrowQuery = "UPDATE BorrowTransaction SET status = ?, return_date = CURDATE() WHERE id = ?";
    String updateBookQuery = "UPDATE Book SET quantity = quantity + 1 WHERE id = ?";

    try (Connection conn = DBConnection.getConnection()) {

        // Step 1: Get book_id
        int bookId = -1;
        try (PreparedStatement stmt = conn.prepareStatement(selectQuery)) {
            stmt.setInt(1, transactionId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                bookId = rs.getInt("book_id");
            } else {
                System.out.println("Transaction not found or already returned.");
                return false;
            }
        }

        // Step 2: Update BorrowTransaction
        try (PreparedStatement stmt = conn.prepareStatement(updateBorrowQuery)) {
            stmt.setString(1, "returned");
            stmt.setInt(2, transactionId);
            stmt.executeUpdate();
        }

        // Step 3: Update Book quantity
        try (PreparedStatement stmt = conn.prepareStatement(updateBookQuery)) {
            stmt.setInt(1, bookId);
            stmt.executeUpdate();
        }

        return true;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

}

