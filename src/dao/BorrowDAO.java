package dao;

import java.sql.*;
import java.time.LocalDate;

public class BorrowDAO {

    public boolean borrowBook(int studentId, int bookId) {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            // Check book quantity
            String checkSql = "SELECT quantity FROM Book WHERE id=?";
            PreparedStatement pstCheck = conn.prepareStatement(checkSql);
            pstCheck.setInt(1, bookId);
            ResultSet rs = pstCheck.executeQuery();
            if (rs.next()) {
                int qty = rs.getInt("quantity");
                if (qty <= 0) return false;

                // Reduce quantity
                String updateSql = "UPDATE Book SET quantity=? WHERE id=?";
                PreparedStatement pstUpdate = conn.prepareStatement(updateSql);
                pstUpdate.setInt(1, qty - 1);
                pstUpdate.setInt(2, bookId);
                pstUpdate.executeUpdate();

                // Insert borrow record
                String insertSql = "INSERT INTO BorrowTransaction (student_id, book_id, borrow_date, status) VALUES (?, ?, ?, ?)";
                PreparedStatement pstInsert = conn.prepareStatement(insertSql);
                pstInsert.setInt(1, studentId);
                pstInsert.setInt(2, bookId);
                pstInsert.setDate(3, Date.valueOf(LocalDate.now()));
                pstInsert.setString(4, "borrowed");
                pstInsert.executeUpdate();

                conn.commit();
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean returnBook(int transactionId, int bookId) {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            // Update borrow transaction
            String updateTxn = "UPDATE BorrowTransaction SET status='returned', return_date=? WHERE id=?";
            PreparedStatement pstTxn = conn.prepareStatement(updateTxn);
            pstTxn.setDate(1, Date.valueOf(LocalDate.now()));
            pstTxn.setInt(2, transactionId);
            pstTxn.executeUpdate();

            // Increase book quantity
            String updateBook = "UPDATE Book SET quantity=quantity+1 WHERE id=?";
            PreparedStatement pstBook = conn.prepareStatement(updateBook);
            pstBook.setInt(1, bookId);
            pstBook.executeUpdate();

            conn.commit();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
